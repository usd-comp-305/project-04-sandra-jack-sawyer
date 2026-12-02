package edu.sandiego.comp305;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LootGeneratorTest {

    Random fakeRandom = Mockito.mock(Random.class);

    @Test
    void testGenerateDropCreatesCorrectWeapon() {
        // a roll of 50 in the WeaponTemplate loot pool should be the Shire Hunting Bow
        Lootable[] lootPool = WeaponTemplate.values();
        when(fakeRandom.nextInt(getTotalChance(lootPool))).thenReturn(50);
        LootGenerator lootGenerator = new LootGenerator(fakeRandom);
        Weapon expectedWeapon = WeaponTemplate.SHIRE_HUNTING_BOW.createItem();
        Weapon actualWeapon = (Weapon) lootGenerator.generateDrop(lootPool);

        assertEquals(expectedWeapon.getName(), actualWeapon.getName());
        assertEquals(expectedWeapon.getDamage(), actualWeapon.getDamage());
    }

    @Test
    void testGenerateDropCreatesCorrectArmor() {
        // a roll of 50 in the ArmorTemplate loot pool should be the Orcish Scrap Mail
        Lootable[] lootPool = ArmorTemplate.values();
        when(fakeRandom.nextInt(getTotalChance(lootPool))).thenReturn(50);
        LootGenerator lootGenerator = new LootGenerator(fakeRandom);
        Armor expectedArmor = ArmorTemplate.ORCISH_SCRAP_MAIL.createItem();
        Armor actualArmor = (Armor) lootGenerator.generateDrop(lootPool);

        assertEquals(expectedArmor.getName(), actualArmor.getName());
        assertEquals(expectedArmor.getDefense(), actualArmor.getDefense());
    }

    private int getTotalChance(Lootable[] lootPool) {
        int totalChance = 0;
        for (Lootable template : lootPool) {
            totalChance += template.getRarity().getChance();
        }
        return totalChance;
    }

}
