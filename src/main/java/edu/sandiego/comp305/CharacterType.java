package edu.sandiego.comp305;

public enum CharacterType {
    MAN(33, 5),
    ELF(42, 4),
    DWARF(36, 8),
    HOBBIT(20, 2),
    WIZARD(15, 4),
    ORC(10, 6),
    TROLL(50, 16),
    NAZGUL(60, 12);

    private final int maxHealth;

    private final int baseDamage;

    CharacterType(final int maxHealth, final int baseDamage) {
        this.maxHealth = maxHealth;
        this.baseDamage = baseDamage;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getBaseDamage() {
        return baseDamage;
    }

    public boolean isAllyRace() {
        switch (this) {
            case MAN:
            case ELF:
            case DWARF:
            case HOBBIT:
            case WIZARD:
                return true;
            default:
                return false;
        }
    }

    public boolean isEnemyRace() {
        return !isAllyRace();
    }
}
