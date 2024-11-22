package com.SofiaMiguel9.projeto;

public abstract class FallingElement {
    protected int x;
    protected int y;
    protected int speed;

    public FallingElement(int x, int y, int speed){
        this.x = x;
        this.y = y;
        this.speed = speed;
    }

    public int getY() {
        return y;
    }

    public int getX() {
        return x;
    }
}
