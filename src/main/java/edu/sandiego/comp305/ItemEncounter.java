package edu.sandiego.comp305;

import java.io.PrintStream;
import java.util.Scanner;

public final class ItemEncounter extends Event {
    private final Item item;

    public ItemEncounter(Item item) {
        super("Item Encounter", "You found an item! Will you take it or leave it?");

        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null.");
        }

        this.item = item;
    }

    @Override
    public void execute(PlayableCharacter player, Scanner scanner, PrintStream output) {
        output.println("The item you found is " + item.getName());
        output.println("1. Take item");
        output.println("2. Leave item");

        String input = scanner.nextLine().trim();

        if (input.equals("1")) {
            player.addItem(item);
            output.println("You picked up " + item.getName() + "!");
        } else {
            output.println("You left the item behind.");
        }
    }
}
