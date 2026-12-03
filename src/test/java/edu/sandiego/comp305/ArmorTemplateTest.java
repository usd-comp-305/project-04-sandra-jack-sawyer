package edu.sandiego.comp305;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArmorTemplateTest {

    @Test
    void testCreateItemReturnsCorrectItem() {
        final ArmorTemplate a = ArmorTemplate.HOBBIT_PADDED_JERKIN;
        final Armor armor = a.createItem();
        assertEquals("Hobbit Padded Jerkin", armor.getName());
        assertEquals(5, armor.getDefense());
    }
}
