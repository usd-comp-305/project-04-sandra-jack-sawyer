package edu.sandiego.comp305;

public enum ConsumableTemplate implements Lootable {
    ;

    @Override
    public String getName() {
        return "";
    }

    @Override
    public ItemRarity getRarity() {
        return null;
    }

    @Override
    public Consumable createItem() {
        return null;
    }
}
