package com.SofiaMiguel9.projeto;

public class Powerup implements FallingElement {
    protected Position position;
    protected int speed;
    protected String powerupType;

    public Powerup(int x, int y, int speed, String powerupType) {
        this.position = new Position(x, y);
        this.speed = speed;
        this.powerupType = powerupType;
    }

    public int getSpeed(){
        return speed;
    }

    public String getPowerupType(){
        return powerupType;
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

    public void activate(Player player);
}
