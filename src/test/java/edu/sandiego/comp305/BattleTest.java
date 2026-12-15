package edu.sandiego.comp305;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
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
        assertEquals("Scimitar", hero.getEquippedWeapon().getName());
        assertTrue(sink.toString(StandardCharsets.UTF_8).contains("Gorbag falls."));
    }

    @Test
    void playerChoosesWhichEnemyToStrikeFirst() {
        final NPC first = new NPC("Snaga", 30, 1, null, null, NPC.Allegiance.ENEMY, null);
        final NPC second = new NPC("Ugluk", 9, 1, null, null, NPC.Allegiance.ENEMY, null);
        final PlayableCharacter hero = CharacterType.MAN.createPlayable("Aragorn");
        final Battle battle = new Battle("A battle on the field.",
                List.of(), List.of(), List.of(first, second));
        final ByteArrayOutputStream sink = new ByteArrayOutputStream();
        battle.execute(hero, new Scanner("2\n"),
                new PrintStream(sink, true, StandardCharsets.UTF_8));
        final String text = sink.toString(StandardCharsets.UTF_8);
        assertTrue(text.indexOf("You strike Ugluk") < text.indexOf("You strike Snaga"));
        assertFalse(second.isAlive());
    }

    @Test
    void alliesAndEnemiesTakeTurnsAfterThePlayer() {
        final NPC friend = CharacterType.ELF.createNpc("Legolas");
        final NPC orc = new NPC("Snaga", 40, 1, null, null, NPC.Allegiance.ENEMY, null);
        final PlayableCharacter hero = CharacterType.MAN.createPlayable("Aragorn");
        final Battle battle = new Battle("A battle on the field.",
                List.of(friend), List.of(), List.of(orc));
        final ByteArrayOutputStream sink = new ByteArrayOutputStream();
        battle.execute(hero, new Scanner(""),
                new PrintStream(sink, true, StandardCharsets.UTF_8));
        final String text = sink.toString(StandardCharsets.UTF_8);
        final int playerStrike = text.indexOf("You strike Snaga");
        final int allyStrike = text.indexOf("Legolas strikes Snaga");
        final int enemyStrike = text.indexOf("Snaga strikes");
        assertTrue(playerStrike >= 0);
        assertTrue(playerStrike < allyStrike);
        assertTrue(allyStrike < enemyStrike);
    }
}
