package edu.sandiego.comp305;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PlayableCharacterTest {

    @Test
    void addItemPutsItemInInventory() {
        final PlayableCharacter hero = new PlayableCharacter("Frodo", 20, 2, null, null);
        final Weapon sting = new Weapon("Sting", 6);
        hero.addItem(sting);
        assertTrue(hero.getInventory().contains(sting));
        assertTrue(hero.hasItem("Sting"));
    }

    @Test
    void removeItemTakesItemOutOfInventory() {
        final PlayableCharacter hero = new PlayableCharacter("Frodo", 20, 2, null, null);
        final Weapon sting = new Weapon("Sting", 6);
        hero.addToInventory(sting);
        hero.removeItem(sting);
        assertFalse(hero.getInventory().contains(sting));
        assertFalse(hero.hasItem("Sting"));
    }

    @Test
    void hasItemIsFalseWhenTheNameIsAbsent() {
        final PlayableCharacter hero = new PlayableCharacter("Frodo", 20, 2, null, null);
        hero.addToInventory(new Weapon("Sting", 6));
        assertFalse(hero.hasItem("Glamdring"));
    }

    @Test
    void useItemEquipsWeaponFromInventory() {
        final PlayableCharacter hero = new PlayableCharacter("Frodo", 20, 2, null, null);
        final Weapon sting = new Weapon("Sting", 6);
        hero.addToInventory(sting);
        hero.useItem(0);
        assertSame(sting, hero.getEquippedWeapon());
    }

    @Test
    void useItemAppliesConsumableAndKeepsItWhileUsesRemain() {
        final PlayableCharacter hero = new PlayableCharacter("Frodo", 20, 2, null, null);
        final Consumable lembas = new Consumable("Lembas", 5, 2);
        hero.addToInventory(lembas);
        hero.setHealth(10);
        hero.useItem(0);
        assertEquals(15, hero.getHealth());
        assertEquals(1, lembas.getUsesRemaining());
        assertTrue(hero.hasItem("Lembas"));
    }

    @Test
    void depletedConsumableIsRemovedFromInventory() {
        final PlayableCharacter hero = new PlayableCharacter("Frodo", 20, 2, null, null);
        final Consumable lembas = new Consumable("Lembas", 5, 1);
        hero.addToInventory(lembas);
        hero.setHealth(10);
        lembas.use(hero);
        assertEquals(15, hero.getHealth());
        assertFalse(hero.getInventory().contains(lembas));
        assertFalse(hero.hasItem("Lembas"));
    }

    @Test
    void equipIfBetterReplacesAWeakerWeaponOnly() {
        final Weapon sword = new Weapon("Sword", 5);
        final PlayableCharacter hero = new PlayableCharacter("Aragorn", 30, 5, sword, null);
        assertFalse(hero.equipIfBetter(new Weapon("Dagger", 2)));
        assertSame(sword, hero.getEquippedWeapon());
        final Weapon scimitar = new Weapon("Scimitar", 6);
        assertTrue(hero.equipIfBetter(scimitar));
        assertSame(scimitar, hero.getEquippedWeapon());
        assertFalse(hero.equipIfBetter(new Consumable("Lembas", 5, 1)));
    }

    @Test
    void playerActionIsAttack() {
        final PlayableCharacter hero = new PlayableCharacter("Frodo", 20, 2, null, null);
        final Action attack = new Action("Attack");
        assertEquals(attack.getName(), hero.getAction());
    }
}
