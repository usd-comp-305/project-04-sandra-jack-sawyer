package edu.sandiego.comp305;

import java.util.*;

public final class Game {
    private int progress;
    private PlayableCharacter player;
    private

    private Game(PlayableCharacter player) {
        this.player = player;
    }

    public static void main(final String[] args) {
        return;
    }

    public final Character selectCharacter(final PlayableCharacter character) {
        PlayableCharacter player = character;
        return player;
    }

    public final void startGame() {
        progress = 0;
        player = null;

    }

    private final void reasonForGameEnd() {
        //WIP: find a system to track progress and ensure that a game only ends if necessary
    }

    public final void endGame() {
        progress = 0;
        player = null;
        setting = null;
        team = null;

        System.out.println("GAME OVER");
    }

    public int getProgress() {
        return progress;
    }


}
