package edu.sandiego.comp305;

import java.util.Random;
import java.util.*;

public final class EventManager {
    private final List<EventFactory> factories;
    private final Random random;

    public EventManager() {
        random = new Random();

        factories = Arrays.asList(
                new BattleFactory(),
                new EncounterFactory(),
                new ItemEncounterFactory()
        );
    }

    public EventFactory getRandomFactory() {
        int index = random.nextInt(factories.size());
        return factories.get(index);
    }
}
