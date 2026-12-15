package edu.sandiego.comp305;

public abstract class Character {
    private final String name;

    private int health;

    private int maxHealth;

    private final int baseDamage;

    private Weapon equippedWeapon;

    private Armor equippedArmor;

    public Character(final String name, final int maxHealth, final int baseDamage,
                     final Weapon defaultWeapon, final Armor defaultArmor) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.health = maxHealth;
        this.baseDamage = baseDamage;
        this.equippedWeapon = defaultWeapon;
        this.equippedArmor = defaultArmor;
    }

    public abstract String getAction();

    public boolean isAlive() {
        return health > 0;
    }

    public void modifyHealth(final int changeInHealth) {
        health += changeInHealth;
    }

    public void attack(final Character target) {
        final int rawDamage;
        if (equippedWeapon == null) {
            rawDamage = baseDamage;
        } else {
            rawDamage = baseDamage + equippedWeapon.getDamage();
        }
        target.takeDamage(rawDamage);
    }

    public void takeDamage(final int rawDamage) {
        final int damageTaken;
        if (equippedArmor == null) {
            damageTaken = rawDamage;
        } else {
            damageTaken = equippedArmor.calculateDamage(rawDamage);
        }
        health -= damageTaken;
        if (health < 0) {
            health = 0;
        }
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getBaseDamage() {
        return baseDamage;
    }

    public Weapon getEquippedWeapon() {
        return equippedWeapon;
    }

    public Armor getEquippedArmor() {
        return equippedArmor;
    }

    public void setHealth(final int health) {
        this.health = health;
    }

    public void setEquippedWeapon(final Weapon equippedWeapon) {
        this.equippedWeapon = equippedWeapon;
    }

    public void setEquippedArmor(final Armor equippedArmor) {
        this.equippedArmor = equippedArmor;
    }
}
