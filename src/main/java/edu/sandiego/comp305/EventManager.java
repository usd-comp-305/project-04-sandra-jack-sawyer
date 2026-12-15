package edu.sandiego.comp305;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.random.RandomGenerator;

public final class EventManager {
    private final List<EventFactory> factories;

    private final RandomGenerator random;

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

    public EventManager(final List<EventFactory> eventFactories, final RandomGenerator source) {
        factories = new ArrayList<>(eventFactories);
        random = source;
    }

    public EventFactory getRandomFactory() {
        final int index = random.nextInt(factories.size());
        return factories.get(index);
    }
}
