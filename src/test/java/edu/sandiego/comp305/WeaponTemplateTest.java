package edu.sandiego.comp305;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WeaponTemplateTest {

    @Test
    void testCreateItemReturnsCorrectItem() {
        final WeaponTemplate w = WeaponTemplate.ORCISH_JAGGED_BLADE;
        final Weapon weapon = w.createItem();
        assertEquals("Orcish Jagged Blade", weapon.getName());
        assertEquals(10, weapon.getDamage());
    }

}
