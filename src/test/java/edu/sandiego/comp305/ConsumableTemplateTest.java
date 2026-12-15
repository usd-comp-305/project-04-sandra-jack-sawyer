package edu.sandiego.comp305;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ConsumableTemplateTest {

    @Test
    void testCreateItemReturnsCorrectItem() {
        final ConsumableTemplate c = ConsumableTemplate.CRAM;
        final Consumable consumable = c.createItem();
        assertEquals("Cram", consumable.getName());
        assertEquals(15, consumable.getHealthRestore());
        assertEquals(2, consumable.getUsesRemaining());
    }

}
