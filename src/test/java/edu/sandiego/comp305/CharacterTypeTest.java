package edu.sandiego.comp305;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CharacterTypeTest {

    @Test
    void containsAllDesignedRaces() {
        final CharacterType[] expected = {
            CharacterType.MAN,
            CharacterType.ELF,
            CharacterType.DWARF,
            CharacterType.HOBBIT,
            CharacterType.WIZARD,
            CharacterType.ORC,
            CharacterType.TROLL,
            CharacterType.NAZGUL
        };
        assertEquals(expected.length, CharacterType.values().length);
        for (final CharacterType type : expected) {
            assertEquals(type, CharacterType.valueOf(type.name()));
        }
    }

    @Test
    void allyRacesAreNotEnemyRaces() {
        for (final CharacterType type : CharacterType.values()) {
            if (type.isAllyRace()) {
                assertFalse(
                        type.isEnemyRace(),
                        type + " should not be both ally and enemy");
            } else {
                assertTrue(type.isEnemyRace(), type + " should be enemy");
            }
        }
    }

    @Test
    void freePeoplesAreAllies() {
        assertTrue(CharacterType.MAN.isAllyRace());
        assertTrue(CharacterType.ELF.isAllyRace());
        assertTrue(CharacterType.DWARF.isAllyRace());
        assertTrue(CharacterType.HOBBIT.isAllyRace());
        assertTrue(CharacterType.WIZARD.isAllyRace());
    }

    @Test
    void shadowForcesAreEnemies() {
        assertTrue(CharacterType.ORC.isEnemyRace());
        assertTrue(CharacterType.TROLL.isEnemyRace());
        assertTrue(CharacterType.NAZGUL.isEnemyRace());
    }

    @Test
    void eachRaceKeepsItsHealthAndDamage() {
        assertEquals(33, CharacterType.MAN.getMaxHealth());
        assertEquals(5, CharacterType.MAN.getBaseDamage());
        assertEquals(42, CharacterType.ELF.getMaxHealth());
        assertEquals(4, CharacterType.ELF.getBaseDamage());
        assertEquals(36, CharacterType.DWARF.getMaxHealth());
        assertEquals(8, CharacterType.DWARF.getBaseDamage());
        assertEquals(20, CharacterType.HOBBIT.getMaxHealth());
        assertEquals(2, CharacterType.HOBBIT.getBaseDamage());
        assertEquals(15, CharacterType.WIZARD.getMaxHealth());
        assertEquals(4, CharacterType.WIZARD.getBaseDamage());
        assertEquals(10, CharacterType.ORC.getMaxHealth());
        assertEquals(6, CharacterType.ORC.getBaseDamage());
        assertEquals(50, CharacterType.TROLL.getMaxHealth());
        assertEquals(16, CharacterType.TROLL.getBaseDamage());
        assertEquals(60, CharacterType.NAZGUL.getMaxHealth());
        assertEquals(12, CharacterType.NAZGUL.getBaseDamage());
    }
}
