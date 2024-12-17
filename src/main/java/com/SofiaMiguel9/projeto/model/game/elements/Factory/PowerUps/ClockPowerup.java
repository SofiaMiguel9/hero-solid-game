package com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps;

import com.SofiaMiguel9.projeto.model.game.arena.Arena;
import com.SofiaMiguel9.projeto.model.Position;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.FallingElement;
import com.SofiaMiguel9.projeto.model.game.elements.Player;
import com.googlecode.lanterna.graphics.TextGraphics;

public class ClockPowerup implements FallingElement {
    private Position position; // Adiciona o campo posição

    @Override
    public void update() {
        this.position = new Position(position.getX(), position.getY() + 1);
    }


    @Override
    public Position getPosition() {
        return position; // Retorna a posição armazenada
    }

    @Override
    public int getSpeed() {
        return 0; // Velocidade do power-up (pode ser ajustada)
    }

    @Override
    public boolean collidesWith(Player player) {
        return false; // Lógica de colisão (pode ser ajustada)
    }

    @Override
    public void setPosition(int x, double v) {
        this.position = new Position(x, (int) v); // Define a posição
    }
}