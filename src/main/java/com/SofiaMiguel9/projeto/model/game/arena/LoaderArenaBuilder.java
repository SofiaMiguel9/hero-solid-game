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
}
