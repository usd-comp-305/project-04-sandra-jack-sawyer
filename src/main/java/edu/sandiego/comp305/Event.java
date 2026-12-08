package edu.sandiego.comp305;

public abstract class Event {
    private final EventType eventName;

    public Event(final EventType eventName) {
        this.eventName = eventName;
    }

    public final EventType getEventName() {
        return eventName;
    }

    public final void runEvent() {
        return;
    }

    public final String setSetting()
        {
        return "";
        }
}
