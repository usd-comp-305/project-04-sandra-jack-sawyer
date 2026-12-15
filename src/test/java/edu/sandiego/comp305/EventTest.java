package edu.sandiego.comp305;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class EventTest {
    @Test
    public void storesAndReturnsItsEventType() {
        Event event = new TestEvent(EventTemplate.FIND_ITEM);

        assertEquals(EventTemplate.FIND_ITEM, event.getEventName());
    }

    @Test
    public void settingHasAUsableLocationName() {
        Event event = new TestEvent(EventTemplate.ENCOUNTER);

        assertFalse(event.setSetting().isBlank(),
                "An event should provide the location where it takes place.");
    }

    private static final class TestEvent extends Event {
        TestEvent(final EventTemplate eventTemplate) {
            super(eventTemplate);
        }
    }
}
