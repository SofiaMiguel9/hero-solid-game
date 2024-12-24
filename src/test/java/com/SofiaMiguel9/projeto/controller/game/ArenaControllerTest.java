package com.SofiaMiguel9.projeto.controller.game;

import com.SofiaMiguel9.projeto.model.Position;
import com.SofiaMiguel9.projeto.model.game.arena.Arena;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers.InvertControllerBarrier;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers.SpikeBarrier;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.StarPowerup;
import com.SofiaMiguel9.projeto.model.game.elements.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class ArenaControllerTest {
    private ArenaController arenaController;
    private Arena arena;

    @BeforeEach
    void setup() {
        // Initialize a 10x10 arena with a timer of 60 seconds and a score of 0
        arena = new Arena(10, 10, 60, 0);
        arena.setPlayer(new Player(new Position(5, 5))); // Place the player in the center
        arenaController = new ArenaController(arena);
    }

    @Test
    void testDecreaseTimer() {
        int initialTimer = arena.getTimer();
        arena.decreaseTimer(10);

        // Assert timer decreases correctly
        assertEquals(initialTimer - 10, arena.getTimer(), "Timer should decrease by the specified amount.");
    }

    @Test
    void testIncreaseScore() {
        int initialScore = arena.getScore();
        arena.increaseScore(15);

        // Assert score increases correctly
        assertEquals(initialScore + 15, arena.getScore(), "Score should increase by the specified amount.");
    }

    @Test
    void testSpawnSpikeBarrier() throws IOException {
        // Call the method to spawn a spike barrier
        arena.spawnSpikeBarrier();

        // Assert that a SpikeBarrier is added to the falling elements list
        assertTrue(
                arena.getFallingElementList().stream().anyMatch(element -> element instanceof SpikeBarrier),
                "SpikeBarrier should be spawned and added to the falling elements list."
        );
    }

    @Test
    void testSpawnStarPowerup() {
        // Call the method to spawn a StarPowerup
        arena.spawnStarPowerup();

        // Assert that a StarPowerup is added to the falling elements list
        assertFalse(arena.getFallingElementList().isEmpty(), "Falling elements list should not be empty after spawning a StarPowerup.");
        assertTrue(
                arena.getFallingElementList().get(0) instanceof StarPowerup,
                "The first element in the falling elements list should be a StarPowerup."
        );
    }

    @Test
    void testInvertControllerCollision() throws IOException {
        // Add an InvertControllerBarrier to the arena
        InvertControllerBarrier barrier = new InvertControllerBarrier(new Position(5, 5), 1, 1);
        arena.getFallingElementList().add(barrier);

        // Simulate a step to process collisions
        arenaController.step(null, null, System.currentTimeMillis());

        // Assert controls are inverted and invert timer is set
        assertTrue(arena.isControlInverted(), "Controls should be inverted after collision with InvertControllerBarrier.");
        assertEquals(5000, arena.getInvertTimer(), "Invert timer should be set to 5000 milliseconds.");
    }

    @Test
    void testStarPowerupCollision() throws IOException {
        // Add a StarPowerup to the arena at the player's position
        StarPowerup starPowerup = new StarPowerup(new Position(5, 5), 1);
        arena.getFallingElementList().add(starPowerup);

        // Record initial timer and score
        int initialTimer = arena.getTimer();
        int initialScore = arena.getScore();

        // Simulate a step to process collisions
        arenaController.step(null, null, System.currentTimeMillis());

        // Assert timer and score are increased, and the powerup is removed
        assertTrue(arena.getTimer() > initialTimer, "Timer should increase after collision with StarPowerup.");
        assertTrue(arena.getScore() > initialScore, "Score should increase after collision with StarPowerup.");
        assertFalse(
                arena.getFallingElementList().contains(starPowerup),
                "StarPowerup should be removed from the falling elements list after collision."
        );
    }

    @Test
    void testFallingElementRemoval() {
        // Add a SpikeBarrier beyond the arena's height to simulate out-of-bounds
        SpikeBarrier spikeBarrier = new SpikeBarrier(new Position(5, arena.getHeight() + 1), 1, 1);
        arena.getFallingElementList().add(spikeBarrier);

        // Update falling elements
        arena.updateFallingElements();

        // Assert out-of-bounds elements are removed
        assertFalse(
                arena.getFallingElementList().contains(spikeBarrier),
                "Out-of-bounds elements should be removed from the falling elements list."
        );
    }
}
