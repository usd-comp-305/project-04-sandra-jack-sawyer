package edu.sandiego.comp305;

public class EncounterFactory extends EventFactory {
    @Override
    public Event createEvent() {
        return new Encounter();
    }
}
