package com.SofiaMiguel9.projeto.model.game.elements;

import com.SofiaMiguel9.projeto.model.Position;

public class Wall {
    private Position position;

    public Wall(int x, int y){
        this.position = new Position(x, y);
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }
}
