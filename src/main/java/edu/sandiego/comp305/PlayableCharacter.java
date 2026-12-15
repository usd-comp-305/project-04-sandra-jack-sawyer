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
        addToInventory(item);
    }

    public void removeItem(final Item item) {
        removeFromInventory(item);
    }

    public boolean hasItem(final String itemName) {
        for (final Item item : inventory) {
            if (item.getName().equals(itemName)) {
                return true;
            }
        }
        return false;
    }

    public void useItem(final int index) {
        inventory.get(index).use(this);
    }

    public boolean equipIfBetter(final Item drop) {
        if (!(drop instanceof Weapon)) {
            return false;
        }
        final Weapon found = (Weapon) drop;
        final Weapon current = getEquippedWeapon();
        if (current != null && found.getDamage() <= current.getDamage()) {
            return false;
        }
        found.use(this);
        return true;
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
        return "Attack";
    }
}
