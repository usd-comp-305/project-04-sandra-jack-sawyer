package edu.sandiego.comp305;

import java.util.Scanner;
import java.io.PrintStream;

public final class Encounter extends Event {
    private final NPC npc;

    public Encounter(final NPC npc) {
        super("Encounter", "You encountered someone! They seem friendly.");

        if (npc == null) {
            throw new IllegalArgumentException("NPC cannot be null.");
        }

        this.npc = npc;
    }

    @Override
    public void execute(final PlayableCharacter player, final Scanner scanner, final PrintStream output) {
        output.println("\nYou encounter " + npc.getName() + ".");
        output.println(npc.getName() + " offers to join your fellowship.");

        output.println("1. Welcome them");
        output.println("2. Continue your journey");

        output.print("What do you do? ");

        if (!scanner.hasNextLine()) {
            return;
        }

        String choice = scanner.nextLine().trim();

        if (choice.equals("1")) {

            boolean alreadyJoined = false;

            for (NPC companion : player.getCompanions()) {
                if (companion.getName().equals(npc.getName())) {
                    alreadyJoined = true;
                    break;
                }
            }

            if (alreadyJoined) {
                output.println(npc.getName()
                        + " is already part of your fellowship.");
            } else {
                player.addCompanion(npc);
                output.println(npc.getName()
                        + " has joined your fellowship!");
            }

        } else if (choice.equals("2")) {
            output.println("You continue on your journey.");

        } else {
            output.println("You decide not to interact with anyone right now.");
        }
    }

}
