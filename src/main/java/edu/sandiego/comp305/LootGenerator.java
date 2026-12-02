package edu.sandiego.comp305;

import java.util.random.RandomGenerator;

public class LootGenerator {

    private final RandomGenerator rng;

    public LootGenerator(final RandomGenerator rng) {
        this.rng = rng;
    }

    public Item generateDrop(final Lootable[] lootPool) {
        int totalChance = getTotalChance(lootPool);
        int roll = rng.nextInt(totalChance);
        Lootable template = getCorrespondingTemplate(roll, lootPool);
        return template.createItem();
    }

    private int getTotalChance(Lootable[] lootPool) {
        int totalChance = 0;
        for (Lootable template : lootPool) {
            totalChance += template.getRarity().getChance();
        }
        return totalChance;
    }

    private Lootable getCorrespondingTemplate(int roll, Lootable[] lootPool) {
        int cumulativeChance = 0;
        for (Lootable template : lootPool) {
            cumulativeChance += template.getRarity().getChance();
            if (roll < cumulativeChance) {
                return template;
            }
        }
        return lootPool[0];
    }
}
