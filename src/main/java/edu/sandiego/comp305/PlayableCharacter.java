package edu.sandiego.comp305;

import java.util.ArrayList;

public class PlayableCharacter extends Character {
    private ArrayList<Item> inventory = new ArrayList<>();

    private ArrayList<NPC> companions = new ArrayList<>();

    public PlayableCharacter(final String name, final int maxHealth, final int baseDamage,
                             final Weapon defaultWeapon, final Armor defaultArmor) {
        super(name, maxHealth, baseDamage, defaultWeapon, defaultArmor);
    }

    public void addItem(final Item item) {

    }

    public void removeItem(final Item item) {

    }

    public boolean hasItem(final String itemName) {
        return false;
    }

    public void useItem(final int index) {

    }

    public void addCompanion(final NPC ally) {
        companions.add(ally);
    }

    public void addToInventory(final Item item) {
        inventory.add(item);
    }

    public void removeFromInventory(final Item item) {
        inventory.remove(item);
    }

    public ArrayList<NPC> getCompanions() {
        return new ArrayList<NPC>(companions);
    }

    public ArrayList<Item> getInventory() {
        return new ArrayList<>(inventory);
    }

    @Override
    public String getAction() {
        return "";
    }
}
