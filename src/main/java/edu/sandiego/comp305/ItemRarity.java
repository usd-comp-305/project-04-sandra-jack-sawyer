package edu.sandiego.comp305;

public enum ItemRarity {
    COMMON("common", 40),
    UNCOMMON("uncommon", 30),
    RARE("rare", 15),
    EPIC("epic", 10),
    LEGENDARY("legendary", 4),
    MYTHIC("mythic", 1);

    private final String label;

    private final int chance;

    private ItemRarity(final String label, final int chance) {
        this.label = label;
        this.chance = chance;
    }

    public int getChance() {
        return chance;
    }

    @Override
    public String toString() {
        return label;
    }
}
