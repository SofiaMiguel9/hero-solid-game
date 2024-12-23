package com.SofiaMiguel9.projeto.model;

import java.util.Objects;

public class Position {
    private final int x;
    private final int y;

    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }


    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }


    public Position getLeft() {
        return new Position(x-1,y);
    }

    public Position getRight(){
        return new Position(x+1,y);
    }

    public Position getDown() {
        return new Position(x, y + 1);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Position)) return false;
        Position position = (Position) obj;
        return x == position.x && y == position.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y); // Generates a hash code using x and y
    }
}
