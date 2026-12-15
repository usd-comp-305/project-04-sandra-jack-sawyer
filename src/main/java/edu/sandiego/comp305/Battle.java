package edu.sandiego.comp305;

public final class Battle extends Event {
    private final NPC foe;

    public Battle(NPC foe) {
        super("Battle", "A battle has started! Your alliance has been challenged by a foe!");
        this.foe = foe;
    }

    @Override
    public void execute() {
        // Handle combat turns
        System.out.println("Battle has started!");
        // Calculate damage
        // Check player and enemy health
        // Determine winner
    }
}
