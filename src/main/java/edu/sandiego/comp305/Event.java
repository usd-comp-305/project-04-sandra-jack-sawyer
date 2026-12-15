package edu.sandiego.comp305;

import java.io.PrintStream;
import java.util.Scanner;

public abstract class Event {
    private final String name;

    private final String description;

    public Event(final String name, final String description) {
        this.name = name;
        this.description = description;
    }

    public final String getName() {
        return name;
    }

    public final String getDescription() {
        return description;
    }

    public abstract void execute(final PlayableCharacter player, final Scanner scanner,
                                 final PrintStream output);
}
