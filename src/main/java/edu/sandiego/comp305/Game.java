package edu.sandiego.comp305;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public final class Game {
    private static final int FINAL_CHAPTER = 4;

    private final Scanner scanner;

    private final PrintStream output;

    private final List<CharacterType> characterOptions;

    private final List<NPC> fellowship;

    private final EventManager eventManager;

    private int progress;

    private PlayableCharacter player;

    private Setting setting;

    public Game() {
        this(new Scanner(System.in, StandardCharsets.UTF_8), System.out);
    }

    public Game(final Scanner input, final PrintStream gameOutput) {
        this(input, gameOutput, new EventManager());
    }

    @SuppressFBWarnings(
            value = "EI_EXPOSE_REP2",
            justification = "Scanner, output, and event manager are injected runtime dependencies.")
    public Game(final Scanner input, final PrintStream gameOutput, final EventManager manager) {
        scanner = input;
        output = gameOutput;
        eventManager = manager;
        progress = 0;
        player = null;
        setting = Setting.RIVENDELL;
        fellowship = new ArrayList<>();

        characterOptions = Arrays.asList(CharacterType.MAN, CharacterType.ELF,
                CharacterType.DWARF, CharacterType.HOBBIT, CharacterType.WIZARD);
    }


    public static void main(final String[] args) {
        new Game().startGame();
    }

    @SuppressFBWarnings(
            value = "EI_EXPOSE_REP2",
            justification = "The game intentionally retains the supplied mutable player.")
    public Character selectCharacter(final PlayableCharacter character) {
        if (character == null) {
            throw new IllegalArgumentException("A player character is required.");
        }
        player = character;
        return character;
    }

    public List<NPC> getFellowship() {
        return new ArrayList<>(fellowship);
    }

    public void startGame() {
        progress = 0;
        fellowship.clear();
        output.println("THE SHADOW OF THE ONE RING");
        output.println("A journey of courage, choices, and unlikely friends begins.");
        createPlayer();
        if (player == null) {
            return;
        }
        output.println("\nWelcome, " + player.getName() + ". Your quest begins in Rivendell.");
        formFellowship();
        showStatus();
        travelChapters();
    }

    private void createPlayer() {
        output.println("\nChoose your hero:");
        for (int index = 0; index < characterOptions.size(); index++) {
            final CharacterType type = characterOptions.get(index);
            output.println((index + 1) + ". " + type + " (" + type.getMaxHealth()
                    + " health, " + type.getBaseDamage() + " base damage)");
        }
        final int choice = askForChoice("Enter a number: ", 1, characterOptions.size());
        output.print("What is your hero's name? ");
        final String name = readName();
        player = characterOptions.get(choice - 1).createPlayable(name);
    }

    private String readName() {
        while (scanner.hasNextLine()) {
            final String name = scanner.nextLine().trim();
            if (!name.isEmpty()) {
                return name;
            }
            output.print("Please enter a name: ");
        }
        return "Traveler";
    }

    private void travelChapters() {
        final String[] places = {"The Old Forest", "The Mines of Moria", "The Plains of Rohan",
            "The Black Gate"};
        for (int index = 0; index < places.length && player.getHealth() > 0; index++) {
            progress = index;
            output.println("\nChapter " + (index + 1) + ": " + places[index]);
            if (!playChapter(index)) {
                break;
            }
            showStatus();
        }
        if (player.getHealth() > 0 && progress == FINAL_CHAPTER) {
            output.println("\nAgainst impossible odds, you destroy the Ring and end the Shadow.");
            output.println("Your name will be remembered across Middle-earth. You win!");
        } else {
            output.println("\nYour journey ends before the quest is complete.");
            reasonForGameEnd();
        }
        endGame();
    }

    private boolean playChapter(final int chapter) {
        output.println("1. Take the dangerous direct path");
        output.println("2. Search for help and a safer route");
        output.println("3. Rest and gather your strength");
        final int choice = askForChoice("What do you do? ", 1, 3);
        if (choice == 1) {
            output.println("Enemies bar the path. The Fellowship must fight.");
            Battle.forChapter(chapter, fellowship).execute(player, scanner, output);
        } else if (choice == 2) {
            output.println("The safer road leads you to friends.");
            new Encounter().execute(player, scanner, output);
        } else {
            restoreHealth(6);
            output.println("You rest and recover 6 health.");
            generateEvent(chapter);
        }

        if (player.getHealth() <= 0) {
            return false;
        }

        progress = chapter + 1;

        return true;
    }

    private void formFellowship() {
        output.println("The Fellowship of the Ring is formed.");
        addMember(CharacterType.WIZARD, "Gandalf");
        addMember(CharacterType.MAN, "Aragorn");
        addMember(CharacterType.MAN, "Boromir");
        addMember(CharacterType.ELF, "Legolas");
        addMember(CharacterType.DWARF, "Gimli");
        addMember(CharacterType.HOBBIT, "Samwise");
        addMember(CharacterType.HOBBIT, "Merry");
        addMember(CharacterType.HOBBIT, "Pippin");
        output.println("Nine walk together, counting you.");
    }

    private void addMember(final CharacterType type, final String name) {
        if (player.getName().equals(name)) {
            addCompanion(CharacterType.HOBBIT, "Frodo");
            return;
        }
        addCompanion(type, name);
    }

    private void addCompanion(final CharacterType type, final String name) {
        for (final NPC companion : fellowship) {
            if (companion.getName().equals(name)) {
                return;
            }
        }
        fellowship.add(type.createNpc(name));
        output.println(name + " takes a place in the Fellowship.");
    }

    private void generateEvent(final int chapter) {
        final EventFactory factory = eventManager.getRandomFactory();
        final Event event;
        if (factory instanceof BattleFactory) {
            event = Battle.forChapter(chapter, fellowship);
        } else {
            event = factory.createEvent();
        }
        event.execute(player, scanner, output);
    }

    private int askForChoice(final String prompt, final int minimum, final int maximum) {
        while (true) {
            output.print(prompt);
            if (!scanner.hasNextLine()) {
                return minimum;
            }
            final String answer = scanner.nextLine().trim();
            try {
                final int choice = Integer.parseInt(answer);
                if (choice >= minimum && choice <= maximum) {
                    return choice;
                }
            } catch (NumberFormatException exception) {
                output.println("Please enter a number from " + minimum + " to " + maximum + ".");
            }
            if (!answer.isEmpty()) {
                output.println("Please enter a number from " + minimum + " to " + maximum + ".");
            }
        }
    }

    private void restoreHealth(final int amount) {
        player.setHealth(Math.min(player.getMaxHealth(), player.getHealth() + amount));
    }

    private void showStatus() {
        output.println("Health: " + player.getHealth() + "/" + player.getMaxHealth()
                + " | Fellowship: " + (fellowship.size() + 1) + " | Progress: " + progress
                + "/" + FINAL_CHAPTER);
        output.println("Equipped weapon: " + player.getEquippedWeapon());
        output.println("Equipped armor: " + player.getEquippedArmor());
    }

    private void setSetting(final Setting newSetting) {
        setting = newSetting;
        output.println("You are now in: " + setting);
    }

    private void reasonForGameEnd() {
        if (player.getHealth() <= 0) {
            output.println("You fell in battle. Your fellowship carries your story onward.");
        } else {
            output.println("You turn back and live to fight another day.");
        }
    }

    public void endGame() {
        progress = 0;
        player = null;
        fellowship.clear();
        setSetting(Setting.RIVENDELL);
        output.println("GAME OVER");
    }

    public int getProgress() {
        return progress;
    }

    public Setting getSetting() {
        return setting;
    }
}
