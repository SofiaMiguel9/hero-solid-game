package com.SofiaMiguel9.projeto.model.game.elements;

public class Timer extends Element {
    private int time;
    private int x;
    private int y;

    public Timer(int x, int y) {
        super (x, y);
    }

    public int getTime() {
        return time;
    }

    public void setTime(int time){this.time = time;}

    public void decreaseTime(int amount){
        if (time > 0){
            time -= amount;
        }
    }

    public void increaseTime(int amount){
        if (time > 0){
            time += amount;
        }
    }

    public boolean isTimeFinished(){
        return time<=0;
    }

}
