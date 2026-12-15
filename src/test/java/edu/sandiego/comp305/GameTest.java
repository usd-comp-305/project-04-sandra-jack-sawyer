package edu.sandiego.comp305;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GameTest {

    @Test
    void selectCharacterStoresTheHero() {
        final ByteArrayOutputStream sink = new ByteArrayOutputStream();
        final Game game = new Game(new Scanner(""),
                new PrintStream(sink, true, StandardCharsets.UTF_8));
        final PlayableCharacter hero = CharacterType.MAN.createPlayable("Aragorn");
        assertSame(hero, game.selectCharacter(hero));
    }

    @Test
    void selectCharacterRejectsAMissingHero() {
        final ByteArrayOutputStream sink = new ByteArrayOutputStream();
        final Game game = new Game(new Scanner(""),
                new PrintStream(sink, true, StandardCharsets.UTF_8));
        assertThrows(IllegalArgumentException.class, () -> game.selectCharacter(null));
    }

    @Test
    void scriptedJourneyReachesTheEndAndResets() {
        final String input = "1\nAragorn\n3\n3\n3\n3\n";
        final ByteArrayOutputStream sink = new ByteArrayOutputStream();
        final List<EventFactory> factories = List.of(new EncounterFactory());
        final EventManager events = new EventManager(factories, new Random(0));
        final PrintStream output = new PrintStream(sink, true, StandardCharsets.UTF_8);
        final Game game = new Game(new Scanner(input), output, events);
        game.startGame();
        final String text = sink.toString(StandardCharsets.UTF_8);
        assertTrue(text.contains("Welcome, Aragorn"));
        assertTrue(text.contains("The Fellowship of the Ring is formed."));
        assertTrue(text.contains("Gandalf"));
        assertTrue(text.contains("Frodo"));
        assertTrue(text.contains("You win!"));
        assertTrue(text.contains("GAME OVER"));
        assertEquals(0, game.getProgress());
        assertEquals(Setting.RIVENDELL, game.getSetting());
        assertTrue(game.getFellowship().isEmpty());
    }
}
