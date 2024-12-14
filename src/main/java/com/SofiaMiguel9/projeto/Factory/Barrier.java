package com.SofiaMiguel9.projeto.Factory;

import com.SofiaMiguel9.projeto.Player;
import com.SofiaMiguel9.projeto.Position;

public class Barrier implements FallingElement {
    private Position position;
    private int speed;

    public Barrier(int x, int y, int speed) {
        this.position = new Position(x, y);
        this.speed = speed;
    }

    @Override
    public int getSpeed() {
        return speed;
    }

    @Override
    public void update() {
        position.move(0, speed); // Move down by increasing y
    }

    @Override
    public void draw() {

    }

    @Override
    public Position getPosition() {
        return position;
    }

    @Override
    public boolean CollidesWith(Player player){
        return this.position.getX() == player.getPosition().getX()
                && this.position.getY() == player.getPosition().getY();
    }
}
