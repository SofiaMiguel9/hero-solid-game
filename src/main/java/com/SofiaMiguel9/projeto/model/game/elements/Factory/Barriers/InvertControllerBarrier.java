package com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers;

import com.SofiaMiguel9.projeto.model.Position;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.FallingElement;
import com.SofiaMiguel9.projeto.model.game.elements.Player;

public class InvertControllerBarrier implements FallingElement {
    private Position position;
    private int speed;
    private int width; // New field to control the width of the barrier

    public InvertControllerBarrier(Position position, int speed, int width) {
        this.position = position;
        this.speed = speed;
        this.width = width; // Set width based on the input
    }

    @Override
    public void update() {
        position = new Position(position.getX(), position.getY() + speed);
    }

    @Override
    public Position getPosition() {
        return position;
    }

    @Override
    public int getSpeed() {
        return speed;
    }

    public int getWidth() {
        return width;
    }

    @Override
    public boolean collidesWith(Player player) {

        return false;
    }

    @Override
    public void setPosition(int x, double y) {
        this.position = new Position(x, (int) y); // Update the position
    }
}