package edu.sandiego.comp305;

public enum WeaponTemplate implements Lootable {
    ORCISH_JAGGED_BLADE("Orcish Jagged Blade", "", 10, ItemRarity.COMMON),
    SHIRE_HUNTING_BOW("Shire Hunting Bow", "", 12, ItemRarity.COMMON),
    GONDORIAN_BROADSWORD("Gondorian Broadsword", "", 15, ItemRarity.COMMON),
    URUK_HAI_CLEAVER("Uruk-hai Cleaver", "", 18, ItemRarity.COMMON),

    ROHAN_CAVALRY_SPEAR("Rohan Cavalry Spear", "", 22, ItemRarity.UNCOMMON),
    DWARVEN_MATTOCK("Dwarven Mattock", "", 25, ItemRarity.UNCOMMON),
    HARADRIM_SCIMITAR("Haradrim Scimitar", "", 28, ItemRarity.UNCOMMON),
    URUK_HAI_CROSSBOW("Uruk-hai Crossbow", "", 32, ItemRarity.UNCOMMON),

    BARROW_BLADE("Barrow-blade", "", 36, ItemRarity.RARE),
    MORGUL_KNIFE("Morgul-knife", "", 40, ItemRarity.RARE),
    DURINS_AXE("Durin's Axe", "", 45, ItemRarity.RARE),
    HERUGRIM("Herugrim", "", 50, ItemRarity.RARE),

    STING("Sting", "", 56, ItemRarity.EPIC),
    ORCRIST("Orcist", "", 62, ItemRarity.EPIC),
    BOW_OF_THE_GALADHRIM("Bow of the Galadhrim", "", 68, ItemRarity.EPIC),

    AEGLOS("Aeglos", "", 76, ItemRarity.LEGENDARY),
    GLAMDRING("Glamdring", "", 84, ItemRarity.LEGENDARY),
    ANDURIL("Andúril", "", 92, ItemRarity.LEGENDARY),

    MACE_OF_SAURON("Mace of Sauron", "", 105, ItemRarity.MYTHIC),
    GROND("Grond", "", 120, ItemRarity.MYTHIC);

    private final String name;

    private final String description;

    private final int damage;

    private final ItemRarity rarity;

    private WeaponTemplate(final String name, final String description,
                           final int damage, final ItemRarity rarity) {
        this.name = name;
        this.description = description;
        this.damage = damage;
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
    public Weapon createItem() {
        return new Weapon(name, description, rarity, damage);
    }
}
