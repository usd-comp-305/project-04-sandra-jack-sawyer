package edu.sandiego.comp305;

// Sandra: armory owner — Item, Weapon, and Armor per project-design.puml.

public abstract class Item {
    private final String name;

    private final String description;

    private final ItemRarity rarity;

    public Item(final String name, final String description, final ItemRarity rarity) {
        this.name = name;
        this.description = description;
        this.rarity = rarity;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public ItemRarity getRarity() {
        return rarity;
    }

    public abstract void use(final PlayableCharacter character);

    @Override
    public abstract String toString();
}
