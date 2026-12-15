package edu.sandiego.comp305;

import java.util.Random;

public class EncounterFactory extends EventFactory {
    private final Random random = new Random();

    @Override
    public Event createEvent() {
        CharacterType[] allies = {
                CharacterType.MAN,
                CharacterType.ELF,
                CharacterType.DWARF,
                CharacterType.HOBBIT,
                CharacterType.WIZARD
        };

        CharacterType type = allies[random.nextInt(allies.length)];

        NPC companion = type.createNpc("Traveler");

        return new Encounter(companion);
    }
}
