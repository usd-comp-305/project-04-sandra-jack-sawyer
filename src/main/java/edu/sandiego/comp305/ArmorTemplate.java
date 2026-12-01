package edu.sandiego.comp305;

public enum ArmorTemplate implements Lootable {
    ;

    private final String name;

    private final int defense;

    private final ItemRarity rarity;

    private ArmorTemplate(final String name, final int defense, final ItemRarity rarity) {
        this.name = name;
        this.defense = defense;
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
    public Armor createItem() {
        return null;
    }
}
