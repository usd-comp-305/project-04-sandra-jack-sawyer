package edu.sandiego.comp305;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public final class Battle extends Event {
    private static final int TURN_LIMIT = 30;

    private final List<NPC> fellowship;

    private final List<NPC> allies;

    private final List<NPC> enemies;

    @SuppressFBWarnings(
            value = "EI_EXPOSE_REP2",
            justification = "The battle intentionally updates and tests the supplied foe.")
    public Battle(final NPC foe) {
        this("A battle has started! Your alliance has been challenged by a foe!",
                List.of(), List.of(), List.of(foe));
    }

    public Battle(final String description, final List<NPC> fellowship,
                  final List<NPC> allies, final List<NPC> enemies) {
        super("Battle", description);
        this.fellowship = new ArrayList<>(fellowship);
        this.allies = new ArrayList<>(allies);
        this.enemies = new ArrayList<>(enemies);
    }

    public static String hostSummary(final int chapter) {
        if (chapter == 0) {
            return "The Fellowship of nine is alone in the Old Forest. "
                    + "A Nazgûl bars the path.";
        }
        if (chapter == 1) {
            return "Nine of the Company stand in Moria against a cave-troll and orcs. "
                    + "Hundreds more wait in the dark, about twenty orcs for each companion.";
        }
        if (chapter == 2) {
            return "Éomer's éored of one hundred and twenty riders scouts the plains. "
                    + "Six ride with the Fellowship against eight warg-riders.";
        }
        return "Seven thousand of the West face a Mordor host more than ten times their number. "
                + "Six captains stand with the Fellowship where the line breaks.";
    }

    public static Battle forChapter(final int chapter, final List<NPC> company) {
        final List<NPC> reinforcements = new ArrayList<>();
        final List<NPC> foes = new ArrayList<>();
        if (chapter == 0) {
            addFoes(foes, CharacterType.NAZGUL, "Nazgûl", 1, 0);
        } else if (chapter == 1) {
            addFoes(foes, CharacterType.ORC, "Moria orc", 8, 0);
            foes.add(foe(CharacterType.TROLL, "Cave-troll", true));
        } else if (chapter == 2) {
            addAllies(reinforcements, "Rider of Rohan", 6);
            addFoes(foes, CharacterType.ORC, "Warg-rider", 8, 1);
        } else {
            addAllies(reinforcements, "Captain of the West", 6);
            addFoes(foes, CharacterType.ORC, "Mordor orc", 12, 1);
        }
        return new Battle(hostSummary(chapter), company, reinforcements, foes);
    }

    @Override
    public void execute(final PlayableCharacter player, final Scanner scanner,
                        final PrintStream output) {
        output.println(getDescription());
        printCompany(player, output);
        int turns = 0;
        while (sideAlive(player) && anyAlive(enemies) && turns < TURN_LIMIT) {
            final int healthBefore = healthSum(player);
            if (player.isAlive()) {
                playerTurn(player, scanner, output);
            }
            allyTurns(output);
            enemyTurns(player, output);
            if (healthSum(player) == healthBefore) {
                break;
            }
            turns = turns + 1;
        }
        if (!anyAlive(enemies)) {
            output.println("The enemy force is broken.");
        } else {
            output.println("Your company is overrun.");
        }
        claimLoot(player, output);
    }

    private void playerTurn(final PlayableCharacter player, final Scanner scanner,
                            final PrintStream output) {
        final List<NPC> livingEnemies = living(enemies);
        printNumbers(livingEnemies, output);
        output.println("Enter the number of the enemy you attack.");
        final String command = readLine(scanner);
        final NPC target = livingEnemies.get(choiceIndex(command, livingEnemies.size()));
        strike(player, target, output, true);
    }

    private void allyTurns(final PrintStream output) {
        final List<NPC> friends = livingAllies();
        for (int index = 0; index < friends.size(); index++) {
            final List<NPC> targets = living(enemies);
            if (targets.isEmpty()) {
                return;
            }
            strike(friends.get(index), targets.get(0), output, false);
        }
    }

    private void enemyTurns(final PlayableCharacter player, final PrintStream output) {
        final List<NPC> foes = living(enemies);
        final List<Character> friends = livingFriends(player);
        for (int index = 0; index < foes.size(); index++) {
            if (friends.isEmpty()) {
                return;
            }
            final Character target = friends.get(index % friends.size());
            strike(foes.get(index), target, output, false);
            if (!target.isAlive()) {
                friends.remove(target);
            }
        }
    }

    private void strike(final Character attacker, final Character target,
                        final PrintStream output, final boolean playerAttack) {
        final int before = target.getHealth();
        attacker.attack(target);
        final int dealt = before - target.getHealth();
        if (playerAttack) {
            output.println("You strike " + target.getName() + " for " + dealt + ".");
        } else {
            output.println(attacker.getName() + " strikes " + target.getName()
                    + " for " + dealt + ".");
        }
        if (!target.isAlive()) {
            output.println(target.getName() + " falls.");
        }
    }

    private void claimLoot(final PlayableCharacter player, final PrintStream output) {
        for (final NPC enemy : enemies) {
            if (enemy.isAlive() || enemy.dropLoot() == null) {
                continue;
            }
            final Item drop = enemy.dropLoot();
            if (player.equipIfBetter(drop)) {
                output.println("You equip the " + drop.getName() + ".");
            } else {
                output.println("You leave the " + drop.getName() + ".");
            }
        }
    }

    private void printCompany(final PlayableCharacter player, final PrintStream output) {
        output.println("Friendly forces within reach: " + (livingFriends(player).size()));
        output.println("Enemy forces within reach: " + enemies.size());
    }

    private void printNumbers(final List<NPC> livingEnemies, final PrintStream output) {
        for (int index = 0; index < livingEnemies.size(); index++) {
            final NPC enemy = livingEnemies.get(index);
            output.println((index + 1) + ". " + enemy.getName() + " ("
                    + enemy.getHealth() + " health)");
        }
    }

    private List<NPC> livingAllies() {
        final List<NPC> living = new ArrayList<>();
        addLiving(living, fellowship);
        addLiving(living, allies);
        return living;
    }

    private List<Character> livingFriends(final PlayableCharacter player) {
        final List<Character> living = new ArrayList<>();
        if (player.isAlive()) {
            living.add(player);
        }
        living.addAll(livingAllies());
        return living;
    }

    private static void addLiving(final List<NPC> destination, final List<NPC> source) {
        for (final NPC npc : source) {
            if (npc.isAlive()) {
                destination.add(npc);
            }
        }
    }

    private static List<NPC> living(final List<NPC> source) {
        final List<NPC> living = new ArrayList<>();
        addLiving(living, source);
        return living;
    }

    private static boolean anyAlive(final List<NPC> source) {
        return !living(source).isEmpty();
    }

    private boolean sideAlive(final PlayableCharacter player) {
        return !livingFriends(player).isEmpty();
    }

    private int healthSum(final PlayableCharacter player) {
        int total = 0;
        for (final Character friend : livingFriends(player)) {
            total = total + friend.getHealth();
        }
        for (final NPC enemy : enemies) {
            total = total + enemy.getHealth();
        }
        return total;
    }

    private static int choiceIndex(final String command, final int count) {
        final int choice = parsePositive(command);
        if (choice < 1 || choice > count) {
            return 0;
        }
        return choice - 1;
    }

    private static String readLine(final Scanner scanner) {
        if (!scanner.hasNextLine()) {
            return "";
        }
        return scanner.nextLine().trim();
    }

    private static void addAllies(final List<NPC> allies, final String name, final int count) {
        for (int index = 1; index <= count; index++) {
            allies.add(CharacterType.MAN.createNpc(name + " " + index));
        }
    }

    private static void addFoes(final List<NPC> enemies, final CharacterType type,
                                final String name, final int count, final int lootIndex) {
        for (int index = 1; index <= count; index++) {
            final boolean carriesLoot = index == lootIndex;
            enemies.add(foe(type, name + " " + index, carriesLoot));
        }
    }

    private static NPC foe(final CharacterType type, final String name, final boolean carriesLoot) {
        final Item loot;
        if (carriesLoot) {
            loot = type.createStartingWeapon();
        } else {
            loot = null;
        }
        return new NPC(name, type.getMaxHealth(), type.getBaseDamage(),
                type.createStartingWeapon(), type.createStartingArmor(),
                NPC.Allegiance.ENEMY, loot);
    }

    private static int parsePositive(final String command) {
        try {
            return Integer.parseInt(command);
        } catch (NumberFormatException exception) {
            return 0;
        }
    }
}
