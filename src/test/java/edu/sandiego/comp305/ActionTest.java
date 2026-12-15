package edu.sandiego.comp305;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ActionTest {

    @Test
    void actionKeepsItsName() {
        final Action attack = new Action("Attack");
        assertEquals("Attack", attack.getName());
    }
}
