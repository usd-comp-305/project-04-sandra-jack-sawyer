package edu.sandiego.comp305;

// Sandra: implement Weapon (damage) per project-design.puml.

public class Weapon extends Item {
    private final int damage;

    public Weapon(final String name, final String description, final ItemRarity rarity, final int damage) {
        super(name, description, rarity);
        this.damage = damage;
    }

    public int getDamage() {
        return damage;
    }

    @Override
    public void use(final PlayableCharacter character) {
        character.setEquippedWeapon(this);
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (Weapon) - Damage: %d",
                getRarity(), getName(), getDamage());
    }
}
