package edu.sandiego.comp305;

public enum ConsumableTemplate implements Lootable {
    CRAM("Cram", "", 15, 2, ItemRarity.COMMON),

    ATHELAS("Athelas", "", 30, 1, ItemRarity.UNCOMMON),

    LEMBAS_BREAD("Lembas Bread", "", 50, 3, ItemRarity.RARE),

    ENT_DRAUGHT("Ent-draught", "", 85, 1, ItemRarity.LEGENDARY),

    MIRUVOR("Miruvor", "", 120, 2, ItemRarity.MYTHIC);

    private final String name;

    private final String description;

    private final int healthRestore;

    private final int uses;

    private final ItemRarity rarity;

    private ConsumableTemplate(final String name, final String description, final int healthRestore,
                               final int uses, final ItemRarity rarity) {
        this.name = name;
        this.description = description;
        this.healthRestore = healthRestore;
        this.uses = uses;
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
        return new Consumable(name, description, rarity, healthRestore, uses);
    }
}
