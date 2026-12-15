package edu.sandiego.comp305;

public final class ItemEncounter extends Event{
    public ItemEncounter() {
        super("Item Encounter", "You found an item! Will you take it or leave it?");
    }

    @Override
    public void execute() {
        // Give player an item
    }
}
