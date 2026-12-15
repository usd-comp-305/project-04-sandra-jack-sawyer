package edu.sandiego.comp305;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public final class EventManager {
    private final List<EventFactory> factories;

    private final Random random;

    public EventManager() {
        this(Arrays.asList(
                new BattleFactory(),
                new BattleFactory(),
                new BattleFactory(),
                new BattleFactory(),
                new EncounterFactory(),
                new ItemEncounterFactory()
        ), new Random());
    }

    public EventManager(final List<EventFactory> eventFactories, final Random source) {
        factories = new ArrayList<>(eventFactories);
        random = source;
    }

    public EventFactory getRandomFactory() {
        final int index = random.nextInt(factories.size());
        return factories.get(index);
    }
}
