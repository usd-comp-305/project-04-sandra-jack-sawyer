package edu.sandiego.comp305;

import java.io.PrintStream;
import java.util.Scanner;

public final class Encounter extends Event {
    private static final int RECOVERY = 5;

    public Encounter() {
        super("Encounter", "You encountered someone! Are they a friend or foe?");
    }

    @Override
    public void execute(final PlayableCharacter player, final Scanner scanner,
                        final PrintStream output) {
        output.println(getDescription());
        final int missingHealth = player.getMaxHealth() - player.getHealth();
        final int restored;
        if (missingHealth < RECOVERY) {
            restored = missingHealth;
        } else {
            restored = RECOVERY;
        }
        player.setHealth(player.getHealth() + restored);
        output.println("You recover " + restored + " health.");
    }
}
