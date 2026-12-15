package edu.sandiego.comp305;

import java.util.Random;
import java.util.List;


public class ItemEncounterFactory extends EventFactory {
    private final Random rng = new Random();
    private final List<Item> items;

    public ItemEncounterFactory(List<Item> items) {
        this.items = items;
    }

    @Override
    public Event createEvent() {
        int index = rng.nextInt(items.size());
        return new ItemEncounter(items.get(index));
    }
}
