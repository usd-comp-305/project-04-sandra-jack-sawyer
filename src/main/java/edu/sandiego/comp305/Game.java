package edu.sandiego.comp305;

import java.util.*;

public final class Game {
    private int progress;

    private Game() {
    }

    public static void main(final String[] args) {
        LootGenerator lootGenerator = new LootGenerator(new Random());
        int i = 0;
        Item drop;
        while (true) {
            i++;
            drop = lootGenerator.generateDrop(ConsumableTemplate.values());
            System.out.println(drop);
            if (i == 50) {
                break;
            }
        }
    }

    public final Character selectCharacter(final Character character) {
        return character;
    }

    public final void startGame() {
        return;
    }

    public final void endGame() {
        return;
    }

    public int getProgress() {
        return progress;
    }


}
