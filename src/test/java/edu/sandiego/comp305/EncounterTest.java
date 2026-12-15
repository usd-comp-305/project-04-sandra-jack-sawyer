package edu.sandiego.comp305;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

/** Tests the event type and basic construction of an encounter. */
public class EncounterTest {
    @Test
    public void constructorStoresEncounterType() {
        Character player = mock(Character.class);

        Encounter encounter = new Encounter(EventTemplate.ENCOUNTER, player);

        assertEquals(EventTemplate.ENCOUNTER, encounter.getEventName());
    }

    @Test
    public void runEventCanBeCalled() {
        Encounter encounter = new Encounter(EventTemplate.ENCOUNTER, mock(Character.class));

        encounter.executeEvent();
    }
}
