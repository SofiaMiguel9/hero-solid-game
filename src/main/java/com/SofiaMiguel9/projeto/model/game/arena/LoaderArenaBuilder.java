package com.SofiaMiguel9.projeto.model.game.arena;

import com.SofiaMiguel9.projeto.model.game.elements.Player;
import com.SofiaMiguel9.projeto.model.game.elements.Wall;

import java.util.ArrayList;
import java.util.List;

public class LoaderArenaBuilder extends ArenaBuilder {
    private final int width;
    private final int height;

    public LoaderArenaBuilder(int width, int height) {
        this.width = 20;
        this.height = 17;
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
        int X = width / 2;
        int Y = height - 2;
        return new Player(X, Y);
    }

    @Override
    protected List<Wall> createWalls() {
        List<Wall> walls = new ArrayList<>();

        // Top and bottom walls
        for (int x = 0; x < width; x++) {
            walls.add(new Wall(x, 0)); // Top wall
            walls.add(new Wall(x, height - 1)); // Bottom wall
        }

        // Left and right walls
        for (int y = 0; y < height; y++) {
            walls.add(new Wall(0, y)); // Left wall
            walls.add(new Wall(width - 1, y)); // Right wall
        }

        return walls;
    }
}
