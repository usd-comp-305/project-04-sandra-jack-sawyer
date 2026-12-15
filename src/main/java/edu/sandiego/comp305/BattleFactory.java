package edu.sandiego.comp305;

import java.util.Random;

public class BattleFactory extends EventFactory {
    private final Random rng = new Random();

    @Override
    public Event createEvent() {
        CharacterType[] foes = {
                CharacterType.ORC,
                CharacterType.TROLL,
                CharacterType.NAZGUL
        };

        CharacterType type = foes[rng.nextInt(foes.length)];

        NPC foe = type.createNpc("Enemy");

        return new Battle(foe);
    }
}
