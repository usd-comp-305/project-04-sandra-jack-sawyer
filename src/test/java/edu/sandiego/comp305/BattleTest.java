package edu.sandiego.comp305;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BattleTest {

    @Test
    void battleKeepsItsName() {
        final Battle battle = new Battle(CharacterType.ORC.createNpc("Gorbag"));
        assertEquals("Battle", battle.getName());
        assertTrue(battle.getDescription().contains("battle"));
    }

    @Test
    void executeFightsUntilTheFoeFallsAndAwardsLoot() {
        final Weapon loot = new Weapon("Scimitar", 6);
        final NPC orc = new NPC("Gorbag", 10, 6, loot, new Armor("Hide", 1),
                NPC.Allegiance.ENEMY, loot);
        final PlayableCharacter hero = CharacterType.MAN.createPlayable("Aragorn");
        final Battle battle = new Battle(orc);
        final ByteArrayOutputStream sink = new ByteArrayOutputStream();
        battle.execute(hero, new Scanner(""),
                new PrintStream(sink, true, StandardCharsets.UTF_8));
        assertFalse(orc.isAlive());
        assertTrue(hero.isAlive());
        assertTrue(hero.hasItem("Scimitar"));
        assertTrue(sink.toString(StandardCharsets.UTF_8).contains("Gorbag is defeated."));
    }
}
