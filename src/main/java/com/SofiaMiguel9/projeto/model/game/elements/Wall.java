package com.SofiaMiguel9.projeto.model.game.elements;

import com.SofiaMiguel9.projeto.model.Position;

public class Wall {
    private Position position;
    private int height;
    private int width;

    public Wall(int x, int y, int height, int width){

        this.position = new Position(x, y);
        this.height = height;
        this.width = width;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public boolean collidesWith(int x, int y, int rectWidth, int rectHeight) {

        int wallX = position.getX();

        int wallY = position.getY();


        return (x < wallX + width && x + rectWidth > wallX &&

                y < wallY + height && y + rectHeight > wallY);
    }
}
