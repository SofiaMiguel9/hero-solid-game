package com.SofiaMiguel9.projeto.model.game.arena;

import com.SofiaMiguel9.projeto.model.Position;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers.WallBarrier;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.FallingElement;
import com.SofiaMiguel9.projeto.model.game.elements.Player;
import com.SofiaMiguel9.projeto.model.game.elements.Wall;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class LoaderArenaBuilder extends ArenaBuilder {
    private final int width;
    private final int height;

    private final List<FallingElement> fallingElementList = new ArrayList<>();

    public LoaderArenaBuilder(int width, int height) {
        this.width = width;
        this.height = height;
    }

    @Override
    protected int getWidth() {
        return width;
    }

    @Override
    protected int getHeight() {
        return height;
    }

    @Override
    protected int getInitialScore() {
        return 0; // Default score
    }

    @Override
    protected int getInitialTimer() {
        return 40; // Default timer
    }

    @Override
    protected Player createPlayer() {
        // Cria uma nova instância de Player com a posição no centro
        int X = width / 2;
        int Y = height - 2;
        return new Player(new Position(X, Y)); // Chama o construtor correto de Player
    }

    @Override
    protected List<Wall> createWalls() {
        List<Wall> walls = new ArrayList<>();

        // Top and bottom walls
        for (int x = 0; x < width; x++) {
            walls.add(new Wall(new Position(x, 0))); // Top wall
            walls.add(new Wall(new Position(x, height - 1))); // Bottom wall
        }

        // Left and right walls
        for (int y = 0; y < height; y++) {
            walls.add(new Wall(new Position(0, y))); // Left wall
            walls.add(new Wall(new Position(width - 1, y))); // Right wall
        }

        return walls;
    }


    @Override
    protected void spawnWallBarrier() {
        Random rand = new Random();

        // Ensure the barrier fits within the arena horizontally
        int bwidth = rand.nextInt(14) + 1;  // Random width between 1 and 14 for the barrier
        int x = rand.nextInt(width - bwidth);  // Ensure the barrier fits, factoring in its width

        int speed = 1;  // Speed at which the barrier falls

        // Double-check that the barrier's starting position does not exceed the arena bounds
        if (x + bwidth > width) {
            x = width - bwidth;  // Adjust x if the barrier width exceeds the arena's right edge
        }

        // Now create the wall barrier with the adjusted x and width
        WallBarrier wallBarrier = new WallBarrier(new Position(x, 0), speed, bwidth);
        fallingElementList.add(wallBarrier);  // Add the wall barrier to the falling elements list
    }

    @Override
    protected void updateFallingElements() {
        for (FallingElement fallingElement : fallingElementList) {
            fallingElement.update(); // Update each falling element's position
        }
    }
}
