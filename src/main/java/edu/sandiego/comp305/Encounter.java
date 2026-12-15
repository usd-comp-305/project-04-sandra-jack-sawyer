package edu.sandiego.comp305;

public final class Encounter extends Event {
    public Encounter() {
        super("Encounter", "You encountered someone! Are they a friend or foe?");
    }

    @Override
    public void execute() {
        // Handle story encounter
    }

}
