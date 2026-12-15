package edu.sandiego.comp305;

import java.util.Scanner;
import java.io.PrintStream;

public final class Battle extends Event {
    private final NPC foe;

    public Battle(final NPC foe) {
        super("Battle", "A battle has started! Your alliance has been challenged by a foe!");

        if (foe == null) {
            throw new IllegalArgumentException("Enemy cannot be null.");
        }

        this.foe = foe;
    }

    @Override
    public void execute(final PlayableCharacter player, final Scanner scanner, final PrintStream output) {
        output.println("\n" + foe.getName() + " challenges you!");

        while (player.getHealth() > 0 && foe.getHealth() > 0) {
            output.println("\nYour health: " + player.getHealth());
            output.println(foe.getName() + "'s health: " + foe.getHealth());

            output.print("\nWhat do you do? ");

            output.println("1. Attack");
            output.println("2. Defend");

            if (!scanner.hasNextLine()) {
                return;
            }

            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                int damage = Math.max(1, player.getBaseDamage() - foe.getEquippedArmor().getDefense());
                foe.modifyHealth(-damage);

                output.println("You attack " + foe.getName() + " for " + damage + " damage!");

            } else if (choice.equals("2")) {
                output.println("You prepare to defend yourself.");

                int enemyDamage = Math.max(1, foe.getBaseDamage() - player.getEquippedArmor().getDefense());
                enemyDamage = Math.max(1, enemyDamage / 2);
                player.modifyHealth(-enemyDamage);

                output.println(foe.getName() + " attacks, but you defend!");
                output.println("You take " + enemyDamage + " damage.");

                continue;

            } else {
                output.println("Invalid choice. Try again.");
                continue;
            }

            if (foe.getHealth() > 0) {
                int enemyDamage = Math.max(1, foe.getBaseDamage() - player.getEquippedArmor().getDefense());
                player.modifyHealth(-enemyDamage);

                output.println(foe.getName() + " attacks you for " + enemyDamage + " damage!");
            }
        }

        if (player.getHealth() > 0) {
            output.println("\nYou defeated " + foe.getName() + "!");
        } else {
            output.println("\nYou were defeated by " + foe.getName() + ".");
        }
    }
}
