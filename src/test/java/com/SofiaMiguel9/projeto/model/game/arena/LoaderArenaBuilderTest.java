package com.SofiaMiguel9.projeto.model.game.arena;

import com.SofiaMiguel9.projeto.model.Position;
import com.SofiaMiguel9.projeto.model.game.elements.Player;
import com.SofiaMiguel9.projeto.model.game.elements.Wall;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class LoaderArenaBuilderTest {

    private LoaderArenaBuilder loaderArenaBuilder;
    private final int width = 10;
    private final int height = 5;

    @BeforeEach
    public void setUp() {
        loaderArenaBuilder = new LoaderArenaBuilder(width, height);
    }

    @Test
    public void testGetWidth() {
        // Test if the width is correctly returned
        assertEquals(width, loaderArenaBuilder.getWidth());
    }

    @Test
    public void testGetHeight() {
        // Test if the height is correctly returned
        assertEquals(height, loaderArenaBuilder.getHeight());
    }

    @Test
    public void testGetInitialScore() {
        // Test if the initial score is 0
        assertEquals(0, loaderArenaBuilder.getInitialScore());
    }

    @Test
    public void testGetInitialTimer() {
        // Test if the initial timer is 40
        assertEquals(40, loaderArenaBuilder.getInitialTimer());
    }

    @Test
    public void testCreatePlayer() {
        // Test if the player is created with the correct position
        Player player = loaderArenaBuilder.createPlayer();
        Position playerPosition = player.getPosition();

        // Player should be at (width / 2, height - 2)
        assertEquals(width / 2, playerPosition.getX());
        assertEquals(height - 2, playerPosition.getY());
    }

}
