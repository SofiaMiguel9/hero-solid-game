package com.SofiaMiguel9.projeto.model.game.elements;

import com.SofiaMiguel9.projeto.model.Position;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.FallingElement;

public class Player extends Element {
    private boolean missileAvailable = false;

    // Construtor correto com Position
    public Player(Position position) {
        super(position);
    }

    // Construtor vazio para evitar erros
    public Player() {
        super(new Position(0, 0)); // Inicializa o Player na posição (0, 0)
    }

    public boolean collidesWith(FallingElement element) {
        return element.getPosition().equals(this.getPosition());
    }

    public boolean hasMissile() {
        return missileAvailable;
    }

    public void setMissileAvailable() {
        this.missileAvailable = true;
    }

    public void useMissile() {
        if (missileAvailable) {
            missileAvailable = false;
        }
    }
}
