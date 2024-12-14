package com.SofiaMiguel9.projeto.model.game.elements;

import com.SofiaMiguel9.projeto.model.game.elements.Factory.FallingElement;
import com.SofiaMiguel9.projeto.model.Position;

public class Player {
    private Position position;

    public Player(int x, int y) {
        this.position = new Position(x, y);
    }

    public Position getPosition() {
        return position;
    }

    public void move(int dx) {
        position.move(dx, 0); // Move horizontally
    }


    public boolean collidesWith(FallingElement element) {
        return element.collidesWith(this); // Check for collision with a falling element
    }
}