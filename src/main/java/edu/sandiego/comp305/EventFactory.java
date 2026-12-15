package edu.sandiego.comp305;

public abstract class EventFactory {
    public abstract Event createEvent();

    public Event generateEvent() {
        final Event event = createEvent();
        return event;
    }
}
