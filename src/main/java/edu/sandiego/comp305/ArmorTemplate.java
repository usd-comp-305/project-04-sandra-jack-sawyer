package edu.sandiego.comp305;

public enum ArmorTemplate implements Lootable {
    HOBBIT_PADDED_JERKIN("Hobbit Padded Jerkin", "", 5, ItemRarity.COMMON),
    ORCISH_SCRAP_MAIL("Orcish Scrap Mail", "", 8, ItemRarity.COMMON),
    BREE_LAND_LEATHER_TUNIC("Bree-land Leather Tunic", "", 10, ItemRarity.COMMON),
    GONDORIAN_SOLDIER_SURCOAT("Gondorian Soldier Surcoat", "", 12, ItemRarity.COMMON),

    ROHAN_RIDER_HAUBERK("Rohan Rider Hauberk", "", 16, ItemRarity.UNCOMMON),
    RANGER_CLOAK_OF_ITHILIEN("Ranger Cloak of Ithilien", "", 19, ItemRarity.UNCOMMON),
    HARADRIM_SCALE_ARMOR("Haradrim Scale Armor", "", 22, ItemRarity.UNCOMMON),
    URUK_HAI_FORGED_PLATE("Uruk-hai Forged Plate", "", 25, ItemRarity.UNCOMMON),

    DWARVEN_IRON_MAIL("Dwarven Iron Mail", "", 30, ItemRarity.RARE),
    ELVEN_LEAF_WOVEN_CLOAK("Elven Leaf-woven Cloak", "", 34, ItemRarity.RARE),
    CITADEL_GUARD_PLATE("Citadel Guard Plate", "", 38, ItemRarity.RARE),
    EASTERLING_GILDED_PLATE("Easterling Gilded Plate", "", 42, ItemRarity.RARE),

    GONDOLINIAN_CHAINMAIL("Gondolinian Chainmail", "", 48, ItemRarity.EPIC),
    GALADRHIM_SILVER_SCALE("Galadhrim Silver Scale", "", 54, ItemRarity.EPIC),
    ARMOR_OF_THEODEN("Armor of Théoden", "", 60, ItemRarity.EPIC),

    DWARVEN_MITHRIL_TRIMMED_PLATE("Dwarven Mithril-trimmed Plate", "", 68, ItemRarity.LEGENDARY),
    ARMOR_OF_ELENDIL("Armor of Elendil", "", 76, ItemRarity.LEGENDARY),
    DRAGON_HELM_OF_DOR_LOMIN("Dragon-helm of Dor-lómin", "", 84, ItemRarity.LEGENDARY),

    SAURONS_BLACK_PLATE("Sauron’s Black Plate", "", 95, ItemRarity.MYTHIC),
    FRODOS_MITHRIL_COAT("Frodo’s Mithril Coat", "", 110, ItemRarity.MYTHIC);

    private final String name;

    private final String description;

    private final int defense;

    private final ItemRarity rarity;

    private ArmorTemplate(final String name, final String description, int defense, final ItemRarity rarity) {
        this.name = name;
        this.description = description;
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
        return new Armor(name, description, rarity, defense);
    }
}
