package edu.sandiego.comp305;

import org.junit.jupiter.api.Test;

import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EventTest {

    @Test
    void storesAndReturnsItsNameAndDescription() {
        final Event event = new TestEvent();
        assertEquals("Test", event.getName());
        assertEquals("A test event.", event.getDescription());
    }

    private static final class TestEvent extends Event {
        TestEvent() {
            super("Test", "A test event.");
        }

        @Override
        public void execute(final PlayableCharacter player, final Scanner scanner,
                            final PrintStream output) {
            output.println(getName());
        }
    }
}
