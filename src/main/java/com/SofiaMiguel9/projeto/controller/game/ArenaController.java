package com.SofiaMiguel9.projeto.controller.game;

import com.SofiaMiguel9.projeto.Game;
import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.model.game.arena.Arena;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.FallingElement;
import com.SofiaMiguel9.projeto.model.menu.Menu;
import com.SofiaMiguel9.projeto.state.MenuState;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.io.IOException;
import java.util.Random;

public class ArenaController extends GameController {
    private long lastTimerDecrementTime = 0;
    private final PlayerController playerController;
    private long lastSpawnTime = 0; // Track the last spawn time
    private final long spawnCooldown = 2000;
    private final long timerDecrementInterval = 1000;

    public ArenaController(Arena arena) {
        super(arena);
        this.playerController = new PlayerController(arena);
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        long currentTime = System.currentTimeMillis();

        // Check for game end or player quit
        if (action == GUI.ACTION.QUIT || getModel().getTimer() == 0) {
            game.setState(new MenuState(new Menu()));
            return;
        }

        // Handle player actions
        playerController.step(game, action, time);

        // Decrease timer at regular intervals
        if (currentTime - lastTimerDecrementTime >= timerDecrementInterval) {
            getModel().decreaseTimer(1);
            lastTimerDecrementTime = currentTime;
        }

        // Spawn barriers at regular intervals
        if (currentTime - lastSpawnTime >= spawnCooldown) {
            spawnRandomBarrier();
            lastSpawnTime = currentTime;
        }

        // Update falling elements (move them and remove offscreen)
        getModel().updateFallingElements();


    }

    // Separate method for spawning random barriers
    private void spawnRandomBarrier() {
        Arena arena = getModel();

        double randomValue = Math.random();

        if (Math.random() < 0.33) {
            arena.spawnWallBarrier();
        } else if (randomValue >0.33 && randomValue <0.66){
            arena.spawnSpikeBarrier();
        }
        else {
            arena.spawnInvertControllerBarrier();
        }


    }

}
