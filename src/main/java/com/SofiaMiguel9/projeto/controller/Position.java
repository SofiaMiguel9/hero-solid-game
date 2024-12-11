package com.SofiaMiguel9.projeto.controller;

public class Position {
    private int x;
    private int y;

    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void move(int dx, int dy){
        this.x += dx;
        this.y += dy;
    }
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }



}
