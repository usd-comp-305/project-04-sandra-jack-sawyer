package edu.sandiego.comp305;

public interface Lootable {
    public abstract String getName();

    public abstract ItemRarity getRarity();

    public abstract Item createItem();
}
