package com.SofiaMiguel9.projeto.model.game.arena;

import com.SofiaMiguel9.projeto.model.Position;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers.InvertControllerBarrier;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers.SpikeBarrier;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers.WallBarrier;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.FallingElement;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.*;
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

    private boolean isControlInverted;  // Flag for control inversion
    private long invertTimer;  // Timer for control inversion duration

    private List<FallingElement> fallingElementList = new ArrayList<>();
    private List<Wall> walls;

    public Arena(int width, int height, int timer, int score) {
        this.width = width;
        this.height = height;
        this.timer = timer;
        this.score = score;
        this.isControlInverted = false;
        this.invertTimer = 0;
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
            timer = 0;  // Timer should not go negative
        }
        System.out.println("Timer decreased by " + amount + ". New timer: " + timer); // Debugging
    }

    public void increaseTimer(int amount){
        timer+= amount;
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

    public boolean isControlInverted() {
        return isControlInverted;
    }

    public long getInvertTimer() {
        return invertTimer;
    }

    public void setInvertTimer(long invertTimer) {
        this.invertTimer = invertTimer;
    }


    public void setControlInverted(boolean controlInverted) {
        this.isControlInverted = controlInverted;
    }

    public void decreaseInvertTimer(long amount) {
        invertTimer -= amount;
        if (invertTimer <= 0) {
            isControlInverted = false;  // Reset inversion after the timer expires
        }
    }


    public void spawnWallBarrier() {
        Random rand = new Random();
        int bwidth = rand.nextInt(10) + 5;  // Barrier width between 5 and 14
        int x = rand.nextInt(width - bwidth);  // Random x position ensuring the barrier fits inside the arena width

        // Debugging: Check if the barrier width exceeds the width of the arena
        if (x + bwidth > width) {
            System.out.println("ERROR: Barrier exceeds arena bounds! x=" + x + ", bwidth=" + bwidth);
        }

        // Ensure the barrier fits within bounds
        WallBarrier wallBarrier = new WallBarrier(new Position(x+1, 0), 1, bwidth-1);
        fallingElementList.add(wallBarrier);
    }

    public void spawnSpikeBarrier() {
        Random rand = new Random();
        int bwidth = rand.nextInt(10) + 5;  // Barrier width between 5 and 14
        int x = rand.nextInt(width - bwidth);  // Random x position ensuring the barrier fits inside the arena width

        // Debugging: Check if the barrier width exceeds the width of the arena
        if (x + bwidth > width) {
            System.out.println("ERROR: Barrier exceeds arena bounds! x=" + x + ", bwidth=" + bwidth);
        }

        // Ensure the barrier fits within bounds
        SpikeBarrier spikeBarrier = new SpikeBarrier(new Position(x+1, 0), 1, bwidth-1);
        fallingElementList.add(spikeBarrier);
    }

    public void spawnInvertControllerBarrier() {
        Random rand = new Random();
        int bwidth = rand.nextInt(12)+7;  // Barrier width between 5 and 14
        int x = rand.nextInt(width - bwidth);  // Random x position ensuring the barrier fits inside the arena width

        // Debugging: Check if the barrier width exceeds the width of the arena
        if (x + bwidth > width) {
            System.out.println("ERROR: Barrier exceeds arena bounds! x=" + x + ", bwidth=" + bwidth);
        }

        // Ensure the barrier fits within bounds
        InvertControllerBarrier invertControllerBarrier = new InvertControllerBarrier(new Position(x+1, 0), 1, bwidth-1);
        fallingElementList.add(invertControllerBarrier);
    }

    public void spawnMissilePowerup() {
        Random rand = new Random();
        int x = rand.nextInt(width);  // Random x position within the arena's width
        MissilePowerup missilePowerup = new MissilePowerup(new Position(x, 0), 1);
        fallingElementList.add(missilePowerup);
    }

    public void spawnClockPowerup() {
        Random rand = new Random();
        int x = rand.nextInt(width-1)+1;  // Random x position within the arena's width
        ClockPowerup clockPowerup = new ClockPowerup(new Position(x, 0), 1);
        fallingElementList.add(clockPowerup);
    }


    /*public void spawnSlowmoPowerup() {
        Random rand = new Random();
        int x = rand.nextInt(width-1)+1;  // Random x position within the arena's width
        SlowmoPowerup slowmoPowerup = new SlowmoPowerup(new Position(x, 0),1);
        fallingElementList.add(slowmoPowerup);
    }*/

    public void spawnStarPowerup() {
        Random rand = new Random();
        int x = rand.nextInt(width-1)+1;  // Random x position within the arena's width
        StarPowerup starPowerup = new StarPowerup(new Position(x,0),1);
        fallingElementList.add(starPowerup);
    }

    public void spawnShieldPowerup(){
        Random rand = new Random();
        int x = rand.nextInt(width-1)+1;  // Random x position within the arena's width
        ShieldPowerup shieldPowerup = new ShieldPowerup(new Position(x,0),1);
        fallingElementList.add(shieldPowerup);
    }

    public void updateFallingElements() {
        List<FallingElement> toRemove = new ArrayList<>();

        for (FallingElement fallingElement : fallingElementList) {
            fallingElement.update();

            if (fallingElement.getPosition().getY() > height - 2) {
                if (fallingElement instanceof WallBarrier ||
                        fallingElement instanceof SpikeBarrier ||
                        fallingElement instanceof InvertControllerBarrier) {
                    increaseScore(10);
                    increaseTimer(5);
                }
                toRemove.add(fallingElement);
            }
        }

        // Update the player's shield timer
        player.updateShield();

        fallingElementList.removeAll(toRemove);
    }







    public void checkCollisions() {
        List<FallingElement> toRemove = new ArrayList<>();

        for (FallingElement fallingElement : fallingElementList) {
            if (fallingElement.collidesWith(player)) {
                System.out.println("Collision with: " + fallingElement.getClass().getSimpleName());

                // Shield powerup activation
                if (fallingElement instanceof ShieldPowerup) {
                    player.activateShield(60); // Activate shield for 10 seconds (600 ticks)
                    toRemove.add(fallingElement);
                    continue;
                }

                // Barriers
                if (fallingElement instanceof WallBarrier ||
                        fallingElement instanceof SpikeBarrier ||
                        fallingElement instanceof InvertControllerBarrier)
                         {
                    if (player.hasShield()) {
                        System.out.println("Shield absorbed the collision!");
                    } else {
                        if (fallingElement instanceof SpikeBarrier) {
                            decreaseTimer(30);
                            
                        } else if (fallingElement instanceof InvertControllerBarrier){
                            decreaseTimer(15);
                            System.out.println("Inversion Controller hit! Inverting controls...");
                            isControlInverted = true;
                            invertTimer = 5000; //5 segundos invertido
                            toRemove.add(fallingElement);  // Remove the barrier after collision
                            continue;
                        }

                        else {
                            decreaseTimer(15);
                        }
                    }
                    toRemove.add(fallingElement);
                }
                

                if (fallingElement instanceof ClockPowerup) {
                    if (fallingElement.collidesWith(player)) {
                        System.out.println("Clock Powerup collected!");
                        increaseTimer(20); // Increase timer by 10 seconds
                        toRemove.add(fallingElement); // Mark the Clock Powerup for removal
                    }
                }
                if (fallingElement instanceof StarPowerup) {
                    if (fallingElement.collidesWith(player)) {
                        increaseTimer(30); // Increase timer by 10 seconds
                        increaseScore(50);
                        player.activateShield(100);
                        toRemove.add(fallingElement); // Mark the Clock Powerup for removal
                    }
                }
            }

        }
        fallingElementList.removeAll(toRemove);
    }

}
