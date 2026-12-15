package edu.sandiego.comp305;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

/** Tests the event type and basic construction of a battle. */
public class BattleTest {
    @Test
    public void constructorStoresBattleType() {
        Character player = mock(Character.class);

        Battle battle = new Battle(EventTemplate.BATTLE, player);

        assertEquals(EventTemplate.BATTLE, battle.getEventName());
    }

    @Test
    public void runEventCanBeCalled() {
        Battle battle = new Battle(EventTemplate.BATTLE, mock(Character.class));

        battle.executeEvent();
    }
}
