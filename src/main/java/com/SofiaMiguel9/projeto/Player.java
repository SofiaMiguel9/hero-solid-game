package com.SofiaMiguel9.projeto;

public class Player {
    private Position position;
    private Timer time;

    public Player(int x, int y, int time) {
        this.position = new Position(x, y);
        this.time = new Timer(60);
    }

    public void moveLeft() {
        position.move(-1, 0);
    }

    public void moveRight() {
        position.move(1, 0);
    }

    public int getX() {
        return position.getX();
    }

    public int getY() {
        return position.getY();
    }

    public Position getPosition(){
        return position;
    }

    public Timer getTime() {
        return time;
    }
}
