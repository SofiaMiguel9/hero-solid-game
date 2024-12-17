package com.SofiaMiguel9.projeto.model.game.arena;

import com.SofiaMiguel9.projeto.model.Position;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers.SpikeBarrier;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers.WallBarrier;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.FallingElement;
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

    // Clock Powerup - controle de efeito
    private boolean clockPowerupActive = false;
    private long clockPowerupEndTime = 0;

    // Construtor padrão (com parâmetros)
    public Arena(int width, int height, int timer, int score) {
        this.width = width;
        this.height = height;
        this.timer = timer;
        this.score = score;
        this.player = new Player(new Position(width / 2, height - 2)); // Define posição inicial do player
        this.walls = new ArrayList<>();
    }


    // Construtor vazio (valores padrão)
    public Arena() {
        this.width = 20;
        this.height = 20;
        this.timer = 40;  // Timer padrão (60 segundos)
        this.score = 0;   // Score inicial
        this.player = new Player(); // Inicializa o jogador
        this.walls = new ArrayList<>();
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

    // Spawna barreiras
    public void spawnWallBarrier() {
        Random rand = new Random();
        int bwidth = rand.nextInt(14) + 1;
        int x = rand.nextInt(width - bwidth);
        if (x + bwidth > width) {
            x = width - bwidth;
        }
        WallBarrier wallBarrier = new WallBarrier(new Position(x, 0), 1, bwidth);
        fallingElementList.add(wallBarrier);
    }

    public void spawnSpikeBarrier() {
        Random rand = new Random();
        int bwidth = rand.nextInt(14) + 1;
        int x = rand.nextInt(width - bwidth);
        if (x + bwidth > width) {
            x = width - bwidth;
        }
        SpikeBarrier spikeBarrier = new SpikeBarrier(new Position(x, 0), 1, bwidth);
        fallingElementList.add(spikeBarrier);
    }

    // Atualiza os elementos em queda
    public void updateFallingElements() {
        for (FallingElement fallingElement : fallingElementList) {
            fallingElement.update();
        }
        removeOffscreenElements();
    }

    public void removeOffscreenElements() {
        List<FallingElement> toRemove = new ArrayList<>();
        for (FallingElement element : fallingElementList) {
            if (element.getPosition().getY() > height - 2) {
                toRemove.add(element);
            }
        }
        fallingElementList.removeAll(toRemove);
    }

    // Métodos do Clock Powerup
    public void activateClockPowerup() {
        this.clockPowerupActive = true;
        this.clockPowerupEndTime = System.currentTimeMillis() + 15000; // Efeito por 15 segundos
    }

    public boolean isClockPowerupActive() {
        if (clockPowerupActive && System.currentTimeMillis() > clockPowerupEndTime) {
            clockPowerupActive = false;
        }
        return clockPowerupActive;
    }
}
