package com.SofiaMiguel9.projeto;

public class StarPowerup extends Powerup {

    public StarPowerup(int x, int y, int speed) {
        super(x, y, speed);
    }

    @Override
    public void update() {

    }

    @Override
    public void draw() {

    }

    @Override
    public Position getPosition() {
        return null;
    }


    @Override
    public boolean CollidesWith(Player player) {
        return false;
    }

    @Override
    public void activate(Player player) {

    }
}
