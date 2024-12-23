package com.SofiaMiguel9.projeto.controller.game;

import com.SofiaMiguel9.projeto.controller.game.PlayerController;
import com.SofiaMiguel9.projeto.model.Position;
import com.SofiaMiguel9.projeto.model.game.arena.Arena;
import com.SofiaMiguel9.projeto.model.game.elements.Player;
import com.SofiaMiguel9.projeto.model.game.elements.Wall;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class PlayerControllerTest {
    private PlayerController playerController;
    private Player player;
    private Arena arena;

    @BeforeEach
    void setup() {
        arena = new Arena(10, 10, 0, 40);

        player = new Player(new Position(5, 5));
        arena.setPlayer(player);

        arena.setWalls(Arrays.asList()); // No walls initially

        playerController = new PlayerController(arena);
    }

    @Test
    void testMovePlayerLeft() {
        // Move player to the left
        playerController.movePlayerLeft();

        // The player's new position should be (4, 5)
        assertEquals(new Position(4, 5), player.getPosition());
    }

    @Test
    void testMovePlayerRight() {
        // Move player to the right
        playerController.movePlayerRight();

        // The player's new position should be (6, 5)
        assertEquals(new Position(6, 5), player.getPosition());
    }

    @Test
    void testMovePlayerLeftBoundary() {
        // Move player to the left until it hits the boundary
        player.setPosition(new Position(0, 5)); // Set player at the leftmost position
        playerController.movePlayerLeft();

        // The player's position should not change because it's already at the left boundary
        assertEquals(new Position(0, 5), player.getPosition());
    }

    @Test
    void testMovePlayerRightBoundary() {
        // Move player to the right until it hits the boundary
        player.setPosition(new Position(9, 5)); // Set player at the rightmost position
        playerController.movePlayerRight();

        // The player's position should not change because it's already at the right boundary
        assertEquals(new Position(9, 5), player.getPosition());
    }

    @Test
    void testMovePlayerIntoWall() {
        // Add a wall at position (6, 5)
        arena.setWalls(Arrays.asList(new Wall(new Position(6, 5))));

        // Attempt to move player right to position (6, 5) where the wall is
        player.setPosition(new Position(5, 5));
        playerController.movePlayerRight();

        // The player's position should not change because there's a wall
        assertEquals(new Position(5, 5), player.getPosition());
    }


}
