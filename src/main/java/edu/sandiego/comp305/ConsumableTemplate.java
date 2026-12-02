package edu.sandiego.comp305;

public enum ConsumableTemplate implements Lootable {
    ;

    private final String name;

    private final int healthRestore;

    private final ItemRarity rarity;

    private ConsumableTemplate(final String name, final int healthRestore, final ItemRarity rarity) {
        this.name = name;
        this.healthRestore = healthRestore;
        this.rarity = rarity;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public ItemRarity getRarity() {
        return rarity;
    }

    @Override
    public Consumable createItem() {
        return null;
    }
}
