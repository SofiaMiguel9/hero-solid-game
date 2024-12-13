package com.SofiaMiguel9.projeto.model.game.elements;

import com.SofiaMiguel9.projeto.model.Position;

public class Player {
    private Position position;

    public Player(int x, int y) {
        this.position = new Position(x, y);
    }

    public void moveLeft() {
        position.move(-1, 0);
    }

    public void moveRight() {
        position.move(1, 0);
    }

    public int getX() {
        return position.getX();
    }

    public int getY() {
        return position.getY();
    }

    public Position getPosition(){
        return position;
    }

}
