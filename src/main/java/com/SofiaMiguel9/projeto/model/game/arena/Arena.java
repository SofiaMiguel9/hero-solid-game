package com.SofiaMiguel9.projeto.model.game.arena;

import com.SofiaMiguel9.projeto.model.Position;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.FallingElement;
import com.SofiaMiguel9.projeto.model.game.elements.Player;
import com.SofiaMiguel9.projeto.model.game.elements.Wall;

import java.util.List;

public class Arena {
    private final int width;
    private final int height;

    private Player player;
    private int timer;
    private int score;

    private List<FallingElement> fallingElementList;
    private List<Wall> walls;

    public Arena(int width, int height, int timer, int score) {
        this.width = width;
        this.height = height;
        this.timer = timer;
        this.score = score;
    }

    // Getters
    public int getHeight() { return height; }

    public int getWidth() { return width; }

    public Player getPlayer() { return player; }

    public int getTimer() { return timer; }

    public int getScore() { return score; }

    public List<FallingElement> getFallingElementList() { return fallingElementList; }

    public List<Wall> getWalls() { return walls; }

    // Setters
    public void setPlayer(Player player) { this.player = player; }

    public void setFallingElementList(List<FallingElement> fallingElementList) { this.fallingElementList = fallingElementList; }

    public void setWalls(List<Wall> walls) { this.walls = walls; }

    public void decreaseTimer(int amount) {
        timer -= amount;
        if (timer < 0) {
            timer = 0;
        }
    }


    public void increaseScore(int amount) {
        score += amount;
    }


    public boolean isEmpty(Position position) {
        for (Wall wall : walls) {
            if (wall.getPosition().equals(position))
                return false;
        }
        return true;
    }

}
