package edu.sandiego.comp305;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EncounterTest {

    @Test
    void encounterKeepsItsName() {
        final Encounter encounter = new Encounter();
        assertEquals("Encounter", encounter.getName());
    }

    @Test
    void executeRestoresHealthWithoutPassingMaxHealth() {
        final PlayableCharacter hero = CharacterType.HOBBIT.createPlayable("Frodo");
        hero.setHealth(10);
        final Encounter encounter = new Encounter();
        final ByteArrayOutputStream sink = new ByteArrayOutputStream();
        final PrintStream output = new PrintStream(sink, true, StandardCharsets.UTF_8);
        encounter.execute(hero, new Scanner(""), output);
        assertEquals(15, hero.getHealth());
        hero.setHealth(hero.getMaxHealth());
        encounter.execute(hero, new Scanner(""), output);
        assertEquals(hero.getMaxHealth(), hero.getHealth());
    }
}
