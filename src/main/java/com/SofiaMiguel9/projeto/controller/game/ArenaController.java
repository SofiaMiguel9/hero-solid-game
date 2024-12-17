package com.SofiaMiguel9.projeto.controller.game;

import com.SofiaMiguel9.projeto.Game;
import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.model.game.arena.Arena;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.FallingElement;
import com.SofiaMiguel9.projeto.model.menu.Menu;
import com.SofiaMiguel9.projeto.state.MenuState;

import java.io.IOException;
import java.util.Random;

public class ArenaController extends GameController {
    private long lastTimerDecrementTime = 0;
    private final PlayerController playerController;
    private long lastSpawnTime = 0; // Track the last spawn time
    private final double spawnCooldown = 2000;
    private final long timerDecrementInterval = 1000;
    private double difficulty;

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
            getModel().decreaseTimer(1);  // Regular timer decrement (every second)
            lastTimerDecrementTime = currentTime;
        }

        // Spawn barriers at regular intervals
        if (currentTime - lastSpawnTime >= spawnCooldown) {
            spawnRandomFallingElement();
            lastSpawnTime = currentTime;
        }

        // Check for collisions (barriers hitting the player)
        getModel().checkCollisions();  // This is where the timer should decrease on collision

        // Update falling elements (move them and remove offscreen)
        getModel().updateFallingElements();
    }

    // Separate method for spawning random barriers
    private void spawnRandomFallingElement() {
        Arena arena = getModel();
        Random rand = new Random();
        int choice = rand.nextInt(11); // Random number between 0-9
        switch (choice) {
            // Barriers (more frequent)
            case 0:
            case 1:
            case 2:
                arena.spawnWallBarrier();
                break;
            case 3:
            case 4:
                arena.spawnSpikeBarrier();
                break;
            case 5:
                arena.spawnInvertControllerBarrier();
                break;

            // Power-ups (rarer)
            case 6:
                arena.spawnMissilePowerup();
                break;
            case 7:
                arena.spawnClockPowerup();
                break;
            case 8:
                arena.spawnSlowmoPowerup();
                break;
            case 9:
                arena.spawnStarPowerup();
                break;
            case 10:
                arena.spawnShieldPowerup();
                break;
        }
    }
}
