package edu.sandiego.comp305;

public class ItemEncounterFactory extends EventFactory {
    @Override
    public Event createEvent() {
        return new ItemEncounter();
    }
}
