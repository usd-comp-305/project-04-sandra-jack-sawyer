package edu.sandiego.comp305;

// Sandra: implement Armor (defense) per project-design.puml.

public class Armor extends Item {
    private final int defense;

    public Armor(final String name, final String description, final ItemRarity rarity, final int defense) {
        super(name, description, rarity);
        this.defense = defense;
    }

    public int getDefense() {
        return defense;
    }

    public int calculateDamage(final int rawDamage) {
        final int reducedDamage = rawDamage - defense;
        if (reducedDamage < 0) {
            return 0;
        }
        return reducedDamage;
    }

    @Override
    public void use(final PlayableCharacter character) {
        character.setEquippedArmor(this);
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (Armor) - Defense: %d",
                getRarity(), getName(), getDefense());
    }
}
