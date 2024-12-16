package com.SofiaMiguel9.projeto.model.game.arena;

import com.SofiaMiguel9.projeto.model.Position;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.FallingElement;
import com.SofiaMiguel9.projeto.model.game.elements.Player;
import com.SofiaMiguel9.projeto.model.game.elements.Score;
import com.SofiaMiguel9.projeto.model.game.elements.Timer;
import com.SofiaMiguel9.projeto.model.game.elements.Wall;

import java.util.List;

public class Arena {
     int width;
     int height;
     
     private Player player;
     
     private Timer timer;
     
     private Score score;

     private List<FallingElement> fallingElementList;

     private List<Wall> walls;

    public Arena(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }


    public Player getPlayer() {
        return player;
    }

    public Timer getTimer() {
        return timer;
    }

    public Score getScore() {
        return score;
    }

    public List<FallingElement> getFallingElementList() {
        return fallingElementList;
    }

    public void setFallingElementList(List<FallingElement> fallingElementList) {
        this.fallingElementList = fallingElementList;
    }

    public List<Wall> getWalls() {
        return walls;
    }

    public void setWalls(List<Wall> walls) {
        this.walls = walls;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public void setTimer(Timer timer) {
        this.timer = timer;
    }

    public void setScore(Score score) {
        this.score = score;
    }

    public boolean isEmpty(Position position) {
        for (Wall wall : walls)
            if (wall.getPosition().equals(position))
                return false;
        return true;
    }

}
