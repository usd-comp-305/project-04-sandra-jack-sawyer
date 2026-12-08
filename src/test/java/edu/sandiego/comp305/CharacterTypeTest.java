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

    @Test
    void eachRaceKeepsItsStartingGear() {
        assertEquals("Sword", CharacterType.MAN.createStartingWeapon().getName());
        assertEquals(5, CharacterType.MAN.createStartingWeapon().getDamage());
        assertEquals("Chainmail", CharacterType.MAN.createStartingArmor().getName());
        assertEquals(2, CharacterType.MAN.createStartingArmor().getDefense());
        assertEquals("Elven Bow", CharacterType.ELF.createStartingWeapon().getName());
        assertEquals("Axe", CharacterType.DWARF.createStartingWeapon().getName());
        assertEquals("Dagger", CharacterType.HOBBIT.createStartingWeapon().getName());
        assertEquals("Staff", CharacterType.WIZARD.createStartingWeapon().getName());
        assertEquals("Scimitar", CharacterType.ORC.createStartingWeapon().getName());
        assertEquals("Club", CharacterType.TROLL.createStartingWeapon().getName());
        assertEquals("Morgul Blade", CharacterType.NAZGUL.createStartingWeapon().getName());
        assertEquals("Elven Cloak", CharacterType.ELF.createStartingArmor().getName());
        assertEquals("Plate", CharacterType.DWARF.createStartingArmor().getName());
        assertEquals("Mithril Shirt", CharacterType.HOBBIT.createStartingArmor().getName());
        assertEquals("Robes", CharacterType.WIZARD.createStartingArmor().getName());
        assertEquals("Hide", CharacterType.ORC.createStartingArmor().getName());
        assertEquals("Thick Hide", CharacterType.TROLL.createStartingArmor().getName());
        assertEquals("Black Cloak", CharacterType.NAZGUL.createStartingArmor().getName());
    }

    @Test
    void createPlayableUsesRaceStatsAndGear() {
        final PlayableCharacter aragorn = CharacterType.MAN.createPlayable("Aragorn");
        assertEquals("Aragorn", aragorn.getName());
        assertEquals(33, aragorn.getHealth());
        assertEquals(33, aragorn.getMaxHealth());
        assertEquals(5, aragorn.getBaseDamage());
        assertEquals("Sword", aragorn.getEquippedWeapon().getName());
        assertEquals("Chainmail", aragorn.getEquippedArmor().getName());
    }

    @Test
    void createNpcUsesAllegianceFromRace() {
        final NPC legolas = CharacterType.ELF.createNpc("Legolas");
        assertEquals(NPC.Allegiance.ALLY, legolas.getAllegiance());
        assertEquals(42, legolas.getMaxHealth());
        assertEquals("Elven Bow", legolas.getEquippedWeapon().getName());
        final NPC gorbag = CharacterType.ORC.createNpc("Gorbag");
        assertEquals(NPC.Allegiance.ENEMY, gorbag.getAllegiance());
        assertEquals("Scimitar", gorbag.getEquippedWeapon().getName());
    }
}
