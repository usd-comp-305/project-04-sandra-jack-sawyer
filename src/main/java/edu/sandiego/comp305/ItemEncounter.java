package edu.sandiego.comp305;

import java.io.PrintStream;
import java.util.Random;
import java.util.Scanner;

public final class ItemEncounter extends Event {
    public ItemEncounter() {
        super("Item Encounter", "You found a weapon.");
    }

    @Override
    public void execute(final PlayableCharacter player, final Scanner scanner,
                        final PrintStream output) {
        output.println(getDescription());
        final LootGenerator generator = new LootGenerator(new Random(0));
        final Item found = generator.generateDrop(WeaponTemplate.values());
        if (player.equipIfBetter(found)) {
            output.println("You equip the " + found.getName() + ".");
        } else {
            output.println("You leave the " + found.getName() + ".");
        }
    }
}
