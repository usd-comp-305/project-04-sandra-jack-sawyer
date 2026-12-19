package edu.sandiego.comp305;

public enum CharacterType {
    MAN(33, 5, "Sword", 5, "Chainmail", 2),
    ELF(42, 4, "Elven Bow", 4, "Elven Cloak", 1),
    DWARF(36, 8, "Axe", 8, "Plate", 3),
    HOBBIT(20, 2, "Dagger", 2, "Mithril Shirt", 4),
    WIZARD(15, 4, "Staff", 4, "Robes", 1),
    ORC(10, 6, "Scimitar", 6, "Hide", 1),
    TROLL(50, 16, "Club", 16, "Thick Hide", 4),
    NAZGUL(60, 12, "Morgul Blade", 12, "Black Cloak", 2);

    private final int maxHealth;

    private final int baseDamage;

    private final String weaponName;

    private final int weaponDamage;

    private final String armorName;

    private final int armorDefense;

    CharacterType(final int maxHealth, final int baseDamage, final String weaponName,
                  final int weaponDamage, final String armorName, final int armorDefense) {
        this.maxHealth = maxHealth;
        this.baseDamage = baseDamage;
        this.weaponName = weaponName;
        this.weaponDamage = weaponDamage;
        this.armorName = armorName;
        this.armorDefense = armorDefense;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getBaseDamage() {
        return baseDamage;
    }

    public Weapon createStartingWeapon() {
        return new Weapon(weaponName, "", ItemRarity.COMMON, weaponDamage);
    }

    public Armor createStartingArmor() {
        return new Armor(armorName, "", ItemRarity.COMMON, armorDefense);
    }

    public PlayableCharacter createPlayable(final String name) {
        return new PlayableCharacter(name, maxHealth, baseDamage,
                createStartingWeapon(), createStartingArmor());
    }

    public NPC createNpc(final String name) {
        final NPC.Allegiance allegiance;
        if (isAllyRace()) {
            allegiance = NPC.Allegiance.ALLY;
        } else {
            allegiance = NPC.Allegiance.ENEMY;
        }
        return new NPC(name, maxHealth, baseDamage,
                createStartingWeapon(), createStartingArmor(), allegiance, null);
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
