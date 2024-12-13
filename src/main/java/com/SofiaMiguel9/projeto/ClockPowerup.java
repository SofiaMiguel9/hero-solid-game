package com.SofiaMiguel9.projeto;

public class ClockPowerup extends Powerup {
    private Position position;
    private int speed;

    public ClockPowerup(int x, int y, int speed) {
        super(x, y, speed);
    }

    @Override
    public void update() {

    }

    @Override
    public void draw() {

    }


    @Override
    public void activate(Timer timer) {
        timer.increaseTime(10);
    }
}
