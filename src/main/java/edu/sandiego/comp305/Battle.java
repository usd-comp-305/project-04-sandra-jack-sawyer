package edu.sandiego.comp305;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

import java.io.PrintStream;
import java.util.Scanner;

public final class Battle extends Event {
    private static final int TURN_LIMIT = 20;

    private final NPC foe;

    @SuppressFBWarnings(
            value = "EI_EXPOSE_REP2",
            justification = "The battle intentionally updates and tests the supplied foe.")
    public Battle(final NPC foe) {
        super("Battle", "A battle has started! Your alliance has been challenged by a foe!");
        this.foe = foe;
    }

    @Override
    public void execute(final PlayableCharacter player, final Scanner scanner,
                        final PrintStream output) {
        output.println(getDescription());
        output.println(foe.getName() + " moves to attack.");
        int turns = 0;
        while (player.isAlive() && foe.isAlive() && turns < TURN_LIMIT) {
            final int playerHealth = player.getHealth();
            final int foeHealth = foe.getHealth();
            player.attack(foe);
            if (foe.isAlive()) {
                foe.attack(player);
            }
            if (player.getHealth() == playerHealth && foe.getHealth() == foeHealth) {
                break;
            }
            turns = turns + 1;
        }
        if (!foe.isAlive()) {
            output.println(foe.getName() + " is defeated.");
            final Item loot = foe.dropLoot();
            if (loot != null) {
                player.addItem(loot);
                output.println("You found " + loot.getName() + ".");
            }
        } else if (!player.isAlive()) {
            output.println(player.getName() + " has fallen.");
        }
    }
}
