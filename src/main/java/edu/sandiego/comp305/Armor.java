package edu.sandiego.comp305;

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
        return 0;
    }

    @Override
    public void use(final PlayableCharacter character) {
        character.setEquippedArmor(this);
    }

    @Override
    public String toString() {
        return String.format("|%s: armor - defense: %d - rarity: %s|",
                getName(), defense, getRarity().toString());
    }
}
