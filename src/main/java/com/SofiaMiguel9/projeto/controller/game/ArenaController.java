package com.SofiaMiguel9.projeto.controller.game;

import com.SofiaMiguel9.projeto.Game;
import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.model.Position;
import com.SofiaMiguel9.projeto.model.game.arena.Arena;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.FallingElement;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.ClockPowerup;

import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.MissilePowerup;
import com.SofiaMiguel9.projeto.model.menu.Menu;
import com.SofiaMiguel9.projeto.state.MenuState;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ArenaController extends GameController {
    private long lastTimerDecrementTime = 0;
    private final PlayerController playerController;

    private long lastSpawnTime = 0;
    private final long spawnCooldown = 2000;

    private final long timerDecrementInterval = 1000;

    public ArenaController(Arena arena) {
        super(arena);
        this.playerController = new PlayerController(arena);
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        long currentTime = System.currentTimeMillis();

        // Verifica se o jogo termina
        if (action == GUI.ACTION.QUIT || getModel().getTimer() == 0) {
            game.setState(new MenuState(new Menu()));
            return;
        }

        // Processa ações do jogador
        playerController.step(game, action, time);

        // Atualizar timer
        if (currentTime - lastTimerDecrementTime >= timerDecrementInterval) {
            getModel().decreaseTimer(1);
            lastTimerDecrementTime = currentTime;
        }

        // Ajusta cooldown baseado no efeito do ClockPowerup
        long currentSpawnCooldown = getModel().isClockPowerupActive() ? spawnCooldown * 2 : spawnCooldown;

        // Spawna barreiras e powerups
        if (currentTime - lastSpawnTime >= currentSpawnCooldown) {
            spawnRandomElement();
            lastSpawnTime = currentTime;
        }


        // Atualiza elementos em queda
        getModel().updateFallingElements();

        // Verifica colisões com powerups
        checkPowerupCollisions();

        // Ativa míssil ao pressionar "M"
        if (action == GUI.ACTION.USE_POWERUP) {
            useMissile();
        }
    }

    private void spawnRandomElement() {
        Random rand = new Random();
        double randomValue = rand.nextDouble();

        if (randomValue < 0.3) {
            getModel().spawnWallBarrier(); // 30% de chance de WallBarrier
        } else if (randomValue < 0.6) {
            getModel().spawnSpikeBarrier(); // 30% de chance de SpikeBarrier
        } else if (randomValue < 0.8) {
            spawnMissilePowerup(); // 20% de chance de MissilePowerup
        } else {
            spawnClockPowerup(); // 20% de chance de ClockPowerup
        }
    }

    private void spawnMissilePowerup() {
        Random rand = new Random();
        int x = rand.nextInt(getModel().getWidth() - 1);
        int speed = 1;
        MissilePowerup missilePowerup = new MissilePowerup(new Position(x, 0), speed);
        getModel().getFallingElementList().add(missilePowerup);
    }

    private void spawnClockPowerup() {
        Random rand = new Random();
        int x = rand.nextInt(getModel().getWidth() - 1);
        int speed = 1;
        ClockPowerup clockPowerup = new ClockPowerup(new Position(x, 0), speed);
        getModel().getFallingElementList().add(clockPowerup);
    }

    private void checkPowerupCollisions() {
        List<FallingElement> toRemove = new ArrayList<>();
        for (FallingElement element : getModel().getFallingElementList()) {
            if (element.collidesWith(getModel().getPlayer())) {
                if (element instanceof MissilePowerup) {
                    ((MissilePowerup) element).applyEffect(getModel().getPlayer());
                } else if (element instanceof ClockPowerup) {
                    ((ClockPowerup) element).applyEffect(getModel()); // Método corrigido
                }
                toRemove.add(element); // Remove o powerup após ser apanhado
            }
        }
        getModel().getFallingElementList().removeAll(toRemove);
    }

    private void useMissile() {
        if (getModel().getPlayer().hasMissile()) {
            getModel().getPlayer().useMissile();

            // Remove a barreira mais próxima
            List<FallingElement> elements = getModel().getFallingElementList();
            for (FallingElement element : elements) {
                if (element != null) {
                    elements.remove(element); // Remove o primeiro elemento encontrado
                    break;
                }
            }
        }

    }
}
