package edu.sandiego.comp305;

public class BattleFactory extends EventFactory {
    @Override
    public Event createEvent() {
        return new Battle(CharacterType.ORC.createNpc("Orc"));
    }
}
