package com.SofiaMiguel9.projeto.controller.game;

import com.SofiaMiguel9.projeto.Game;
import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.model.Position;
import com.SofiaMiguel9.projeto.model.game.arena.Arena;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.FallingElement;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.ClockPowerup;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.StarPowerup;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.ShieldPowerup;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers.SpikeBarrier;
import com.SofiaMiguel9.projeto.model.menu.Menu;
import com.SofiaMiguel9.projeto.state.MenuState;
import java.io.IOException;
import java.util.Random;

public class ArenaController extends GameController {
    private long lastTimerDecrementTime = 0;
    private final PlayerController playerController;
    private long lastSpawnTime = 0; // Track the last spawn time
    private final long spawnCooldown = 2000; // For barriers

    private long lastPowerupTime = 0; // Track last powerup spawn
    private final long powerupCooldown = 5000; // Time between powerup spawns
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

        // Spawn powerups at regular intervals
        if (currentTime - lastPowerupTime >= powerupCooldown) {
            spawnPowerup();
            lastPowerupTime = currentTime;
        }

        // Update falling elements (move them and remove offscreen)
        getModel().updateFallingElements();
    }

    private void spawnPowerup() {
        Random random = new Random();
        int powerupType = random.nextInt(3); // Choose a random powerup
        FallingElement powerup;

        Position position = new Position(random.nextInt(getModel().getWidth()), 0);
        switch (powerupType) {
            case 0:
                powerup = new ClockPowerup();
                break;
            case 1:
                powerup = new StarPowerup();
                break;
            case 2:
                powerup = new ShieldPowerup();
                break;
            default:
                powerup = new ClockPowerup();
        }
        powerup.setPosition(position.getX(), position.getY()); // Set position
        getModel().getFallingElementList().add(powerup); // Add to arena
    }

    private void spawnRandomBarrier() {
        Random random = new Random();
        Position position = new Position(random.nextInt(getModel().getWidth()), 0);
        int speed = 1; // Default speed
        int width = 3; // Default width
        FallingElement barrier = new SpikeBarrier(position, speed, width); // Provide required arguments
        getModel().getFallingElementList().add(barrier);
    }
}
