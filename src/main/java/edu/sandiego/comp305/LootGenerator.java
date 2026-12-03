package edu.sandiego.comp305;

import java.util.List;
import java.util.random.RandomGenerator;

public class LootGenerator {

    private final RandomGenerator rng;

    public LootGenerator(final RandomGenerator rng) {
        this.rng = rng;
    }

    public Item generateDrop(final List<Lootable> lootPool) {
        final int totalChance = getTotalChance(lootPool);
        final int roll = rng.nextInt(totalChance);
        final Lootable template = getCorrespondingTemplate(roll, lootPool);
        return template.createItem();
    }

    private int getTotalChance(final List<Lootable> lootPool) {
        int totalChance = 0;
        for (Lootable template : lootPool) {
            totalChance += template.getRarity().getChance();
        }
        return totalChance;
    }

    private Lootable getCorrespondingTemplate(final int roll, final List<Lootable> lootPool) {
        int cumulativeChance = 0;
        for (Lootable template : lootPool) {
            cumulativeChance += template.getRarity().getChance();
            if (roll < cumulativeChance) {
                return template;
            }
        }
        return lootPool.getFirst();
    }
}
