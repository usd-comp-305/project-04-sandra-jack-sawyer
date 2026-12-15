package edu.sandiego.comp305;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CharacterTest {

    @Test
    void isAliveWhileHealthRemains() {
        final PlayableCharacter fighter = new PlayableCharacter("Frodo", 20, 2, null, null);
        assertTrue(fighter.isAlive());
    }

    @Test
    void isDeadWhenHealthIsZero() {
        final PlayableCharacter fighter = new PlayableCharacter("Frodo", 20, 2, null, null);
        fighter.setHealth(0);
        assertFalse(fighter.isAlive());
    }

    @Test
    void takeDamageWithoutArmorSubtractsRawDamage() {
        final PlayableCharacter fighter = new PlayableCharacter("Frodo", 20, 2, null, null);
        fighter.takeDamage(7);
        assertEquals(13, fighter.getHealth());
        assertTrue(fighter.isAlive());
    }

    @Test
    void takeDamageWithArmorUsesReducedDamage() {
        final Armor mail = new Armor("Chainmail", 4);
        final PlayableCharacter fighter = new PlayableCharacter("Frodo", 20, 2, null, mail);
        fighter.takeDamage(10);
        assertEquals(14, fighter.getHealth());
    }

    @Test
    void takeDamageDoesNotDropHealthBelowZero() {
        final PlayableCharacter fighter = new PlayableCharacter("Frodo", 5, 2, null, null);
        fighter.takeDamage(12);
        assertEquals(0, fighter.getHealth());
        assertFalse(fighter.isAlive());
    }

    @Test
    void attackDealsBaseDamagePlusWeaponDamage() {
        final Weapon sword = new Weapon("Sword", 5);
        final PlayableCharacter attacker = new PlayableCharacter("Aragorn", 30, 5, sword, null);
        final PlayableCharacter target = new PlayableCharacter("Orc", 40, 2, null, null);
        attacker.attack(target);
        assertEquals(30, target.getHealth());
    }

    @Test
    void attackWithoutWeaponDealsBaseDamage() {
        final PlayableCharacter attacker = new PlayableCharacter("Aragorn", 30, 5, null, null);
        final PlayableCharacter target = new PlayableCharacter("Orc", 40, 2, null, null);
        attacker.attack(target);
        assertEquals(35, target.getHealth());
    }

    @Test
    void attackDamageIsReducedByTargetArmor() {
        final Weapon sword = new Weapon("Sword", 5);
        final Armor mail = new Armor("Mail", 4);
        final PlayableCharacter attacker = new PlayableCharacter("Aragorn", 30, 5, sword, null);
        final PlayableCharacter target = new PlayableCharacter("Orc", 40, 2, null, mail);
        attacker.attack(target);
        assertEquals(34, target.getHealth());
    }

    @Test
    void attackCanReduceTargetToZeroHealth() {
        final Weapon sword = new Weapon("Sword", 20);
        final PlayableCharacter attacker = new PlayableCharacter("Aragorn", 30, 5, sword, null);
        final PlayableCharacter target = new PlayableCharacter("Orc", 10, 2, null, null);
        attacker.attack(target);
        assertEquals(0, target.getHealth());
        assertFalse(target.isAlive());
    }
}
