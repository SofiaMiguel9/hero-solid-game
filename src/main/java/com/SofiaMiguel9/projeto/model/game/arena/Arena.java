package com.SofiaMiguel9.projeto.model.game.arena;

import com.SofiaMiguel9.projeto.model.Position;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers.InvertControllerBarrier;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers.SpikeBarrier;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers.WallBarrier;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.FallingElement;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.ClockPowerup;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.MissilePowerup;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.SlowmoPowerup;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.StarPowerup;
import com.SofiaMiguel9.projeto.model.game.elements.Player;
import com.SofiaMiguel9.projeto.model.game.elements.Wall;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Arena {
    private final int width;
    private final int height;

    private Player player;
    private int timer;
    private int score;

    private List<FallingElement> fallingElementList = new ArrayList<>();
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


    public void spawnWallBarrier() {
        Random rand = new Random();
        int bwidth = rand.nextInt(14) + 1;
        int x = rand.nextInt(width - bwidth);
        if (x + bwidth > width) {
            x = width - bwidth;  // Adjust x if the barrier width exceeds the arena's right edge
        }
        WallBarrier wallBarrier = new WallBarrier(new Position(x,0),1,bwidth);
        fallingElementList.add(wallBarrier);
    }

    public void spawnSpikeBarrier() {
        Random rand = new Random();
        int bwidth = rand.nextInt(14) + 1;
        int x = rand.nextInt(width - bwidth);
        if (x + bwidth > width) {
            x = width - bwidth;  // Adjust x if the barrier width exceeds the arena's right edge
        }
        SpikeBarrier spikeBarrier = new SpikeBarrier(new Position(x, 0), 1, bwidth);
        fallingElementList.add(spikeBarrier);

    }

    public void spawnInvertControllerBarrier(){
        Random rand = new Random();
        int bwidth = rand.nextInt(14) + 1;
        int x = rand.nextInt(width - bwidth);
        if (x + bwidth > width) {
            x = width - bwidth;  // Adjust x if the barrier width exceeds the arena's right edge
        }
        InvertControllerBarrier invertControllerBarrier = new InvertControllerBarrier(new Position(x, 0), 1, bwidth);
        fallingElementList.add(invertControllerBarrier);

    }

    public void spawnMissilePowerup() {
        Random rand = new Random();
        int x = rand.nextInt(width-1)+1;  // Random x position within the arena's width
        MissilePowerup missilePowerup = new MissilePowerup(new Position(x, 0), 1);
        fallingElementList.add(missilePowerup);
    }

    public void spawnClockPowerup() {
        Random rand = new Random();
        int x = rand.nextInt(width-1)+1;  // Random x position within the arena's width
        ClockPowerup clockPowerup = new ClockPowerup(new Position(x, 0), 1);
        fallingElementList.add(clockPowerup);
    }


    public void spawnSlowmoPowerup() {
        Random rand = new Random();
        int x = rand.nextInt(width-1)+1;  // Random x position within the arena's width
        SlowmoPowerup slowmoPowerup = new SlowmoPowerup(new Position(x, 0),1);
        fallingElementList.add(slowmoPowerup);
    }

    public void spawnStarPowerup() {
        Random rand = new Random();
        int x = rand.nextInt(width-1)+1;  // Random x position within the arena's width
        StarPowerup starPowerup = new StarPowerup(new Position(x,0),1);
        fallingElementList.add(starPowerup);
    }



    public void updateFallingElements() {
        for (FallingElement fallingElement : fallingElementList) {
            fallingElement.update(); // Update each falling element's position
        }
        removeOffscreenElements();
    }


    public void removeOffscreenElements() {
        List<FallingElement> toRemove = new ArrayList<>();
        for (FallingElement element : fallingElementList) {
            if (element.getPosition().getY() > height-2) {
                toRemove.add(element); // Mark for removal
            }
        }
        fallingElementList.removeAll(toRemove); // Remove the offscreen elements
    }

}
