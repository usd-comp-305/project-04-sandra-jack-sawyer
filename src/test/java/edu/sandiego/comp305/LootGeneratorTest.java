package edu.sandiego.comp305;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Arrays;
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

    @Test
    void testGenerateDropCreatesCorrectConsumable() {
        // a roll of 50 in the ConsumableTemplate loot pool should be Athelas
        Lootable[] lootPool = ConsumableTemplate.values();
        when(fakeRandom.nextInt(getTotalChance(lootPool))).thenReturn(50);
        LootGenerator lootGenerator = new LootGenerator(fakeRandom);
        Consumable expectedConsumable = ConsumableTemplate.ATHELAS.createItem();
        Consumable actualConsumable = (Consumable) lootGenerator.generateDrop(lootPool);

        assertEquals(expectedConsumable.getName(), actualConsumable.getName());
        assertEquals(expectedConsumable.getHealthRestore(), actualConsumable.getHealthRestore());
        assertEquals(expectedConsumable.getUsesRemaining(), actualConsumable.getUsesRemaining());
    }

    @Test
    void testGenerateDropCreatesCorrectDropWithMultipleLootPools() {
        // a roll of 400 in the combined loot pool should be Hobbit Padded Jerkin
        Lootable[] weaponLootPool = WeaponTemplate.values();
        Lootable[] armorLootPool = ArmorTemplate.values();
        Lootable[] consumableLootPool = ConsumableTemplate.values();
        Lootable[] combinedLootPool = createCombinedLootPool(weaponLootPool, armorLootPool, consumableLootPool);
        when(fakeRandom.nextInt(getTotalChance(combinedLootPool))).thenReturn(400);
        LootGenerator lootGenerator = new LootGenerator(fakeRandom);
        Item expectedItem = ArmorTemplate.HOBBIT_PADDED_JERKIN.createItem();
        Item actualItem = lootGenerator.generateDrop(combinedLootPool);

        assertEquals(expectedItem.getName(), actualItem.getName());
    }

    private int getTotalChance(Lootable[] lootPool) {
        int totalChance = 0;
        for (Lootable template : lootPool) {
            totalChance += template.getRarity().getChance();
        }
        return totalChance;
    }

    private Lootable[] createCombinedLootPool(Lootable[] l1, Lootable[] l2, Lootable[] l3) {
        Lootable[] combinedLootPool = new Lootable[l1.length + l2.length + l3.length];
        System.arraycopy(l1, 0, combinedLootPool, 0, l1.length);
        System.arraycopy(l2, 0, combinedLootPool, l1.length, l2.length);
        System.arraycopy(l3, 0, combinedLootPool, l1.length + l2.length, l3.length);
        return combinedLootPool;
    }

}
