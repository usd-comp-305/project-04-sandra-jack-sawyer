package edu.sandiego.comp305;

public interface Lootable {
    public String getName();
    public ItemRarity getRarity();
    public Item createItem();
}
