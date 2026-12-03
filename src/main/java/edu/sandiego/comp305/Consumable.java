package edu.sandiego.comp305;

public class Consumable extends Item {
    private final int healthRestore;

    private int usesRemaining;

    public Consumable(final String name, final String description, final ItemRarity rarity, final int healthRestore, final int usesRemaining) {
        super(name, description, rarity);
        this.healthRestore = healthRestore;
        this.usesRemaining = usesRemaining;
    }

    public int getHealthRestore() {
        return healthRestore;
    }

    public int getUsesRemaining() {
        return usesRemaining;
    }

    public boolean isDepleted() {
        return usesRemaining == 0;
    }

    @Override
    public void use(final PlayableCharacter character) {
        usesRemaining--;
        character.modifyHealth(healthRestore);

        if (isDepleted()) {
            character.removeItem(this);
        }
    }

    @Override
    public String toString() {
        return String.format("|%s: consumable - health restored: %d" +
                " - uses remaining: %d - rarity: %s|",
                getName(), healthRestore, usesRemaining, getRarity().toString());
    }
}
