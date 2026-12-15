package edu.sandiego.comp305;

public enum ItemRarity {
    COMMON(40),
    UNCOMMON(30),
    RARE(15),
    EPIC(10),
    LEGENDARY(4),
    MYTHIC(1);

    private final int chance;

    private ItemRarity(final int chance) {
        this.chance = chance;
    }

    public int getChance() {
        return chance;
    }
}
