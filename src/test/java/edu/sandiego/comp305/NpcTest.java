package edu.sandiego.comp305;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NpcTest {

    @Test
    void enemyIsHostile() {
        final NPC orc = new NPC("Gorbag", 10, 6, null, null, NPC.Allegiance.ENEMY, null);
        assertTrue(orc.isHostile());
    }

    @Test
    void allyIsNotHostile() {
        final NPC ally = new NPC("Legolas", 42, 4, null, null, NPC.Allegiance.ALLY, null);
        assertFalse(ally.isHostile());
    }

    @Test
    void neutralIsNotHostile() {
        final NPC wanderer = new NPC(
                "Barliman", 15, 1, null, null, NPC.Allegiance.NEUTRAL, null);
        assertFalse(wanderer.isHostile());
    }

    @Test
    void dropLootReturnsTheStoredItem() {
        final Weapon scimitar = new Weapon("Scimitar", 6);
        final NPC orc = new NPC(
                "Gorbag", 10, 6, null, null, NPC.Allegiance.ENEMY, scimitar);
        assertSame(scimitar, orc.dropLoot());
    }

    @Test
    void dropLootReturnsNullWhenNothingWasStored() {
        final NPC ally = new NPC("Legolas", 42, 4, null, null, NPC.Allegiance.ALLY, null);
        assertNull(ally.dropLoot());
    }

    @Test
    void hostileNpcActionIsAttack() {
        final NPC orc = new NPC("Gorbag", 10, 6, null, null, NPC.Allegiance.ENEMY, null);
        final Action attack = new Action("Attack");
        assertEquals(attack.getName(), orc.getAction());
    }

    @Test
    void nonHostileNpcActionIsWait() {
        final NPC ally = new NPC("Legolas", 42, 4, null, null, NPC.Allegiance.ALLY, null);
        final Action wait = new Action("Wait");
        assertEquals(wait.getName(), ally.getAction());
    }
}
