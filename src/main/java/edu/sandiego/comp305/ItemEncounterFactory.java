package edu.sandiego.comp305;

import java.util.Random;

public class ItemEncounterFactory extends EventFactory {
    private final Random rng = new Random();

    private final Lootable[] lootPool;

    public ItemEncounterFactory() {
        Lootable[] weapons = WeaponTemplate.values();
        Lootable[] armor = ArmorTemplate.values();
        Lootable[] consumables = ConsumableTemplate.values();

        lootPool = new Lootable[
                weapons.length + armor.length + consumables.length
                ];

        System.arraycopy(weapons, 0, lootPool, 0, weapons.length);
        System.arraycopy(armor, 0, lootPool, weapons.length, armor.length);
        System.arraycopy(consumables, 0, lootPool,
                weapons.length + armor.length, consumables.length);
    }

    @Override
    public Event createEvent() {
        int index = rng.nextInt(lootPool.length);

        Item item = lootPool[index].createItem();

        return new ItemEncounter(item);
    }
}
