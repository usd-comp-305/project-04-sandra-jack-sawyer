package edu.sandiego.comp305;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import org.w3c.dom.events.Event;

public final class Game {
    private static final int finalChapter = 4;
    private final Scanner scanner;
    private final PrintStream output;
    private final List<CharacterType> characterOptions;
    private int progress;
    private PlayableCharacter player;
    private final List<NPC> fellowship;
    private Setting setting;

    public Game() {
        this(new Scanner(System.in), System.out);
    }

    public Game(final Scanner input, final PrintStream gameOutput) {
        scanner = input;
        output = gameOutput;
        progress = 0;
        player = null;
        setting = Setting.RIVENDELL;
        fellowship = new ArrayList<>();

        characterOptions = Arrays.asList(CharacterType.MAN, CharacterType.ELF,
                CharacterType.DWARF, CharacterType.HOBBIT, CharacterType.WIZARD);
    }

    private final EventFactoryManager eventManager;


    public static void main(final String[] args) {
        new Game().startGame();
    }

    public Character selectCharacter(final PlayableCharacter character) {
        if (character == null) {
            throw new IllegalArgumentException("A player character is required.");
        }
        player = character;
        return player;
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
        addCompanion(CharacterType.ELF, "Legolas");
        addCompanion(CharacterType.DWARF, "Gimli");
        showStatus();
        travelChapters();
    }

    private void createPlayer() {
        output.println("\nChoose your hero:");
        for (int index = 0; index < characterOptions.size(); index++) {
            CharacterType type = characterOptions.get(index);
            output.println((index + 1) + ". " + type + " (" + type.getMaxHealth()
                    + " health, " + type.getBaseDamage() + " base damage)");
        }
        int choice = askForChoice("Enter a number: ", 1, characterOptions.size());
        output.print("What is your hero's name? ");
        String name = readName();
        player = characterOptions.get(choice - 1).createPlayable(name);
    }

    private String readName() {
        while (scanner.hasNextLine()) {
            String name = scanner.nextLine().trim();
            if (!name.isEmpty()) {
                return name;
            }
            output.print("Please enter a name: ");
        }
        return "Traveler";
    }

    private void travelChapters() {
        String[] places = {"The Old Forest", "The Mines of Moria", "The Plains of Rohan",
                "The Black Gate"};
        for (int index = 0; index < places.length && player.getHealth() > 0; index++) {
            progress = index;
            output.println("\nChapter " + (index + 1) + ": " + places[index]);
            if (!playChapter(index)) {
                break;
            }
            showStatus();
        }
        if (player.getHealth() > 0 && progress == finalChapter) {
            output.println("\nAgainst impossible odds, you destroy the Ring and end the Shadow.");
            output.println("Your name will be remembered across Middle-earth. You win!");
        } else {
            output.println("\nYour journey ends before the quest is complete.");
            reasonForGameEnd();
        }
        endGame();
    }
}