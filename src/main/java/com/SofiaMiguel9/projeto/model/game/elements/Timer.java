package com.SofiaMiguel9.projeto.model.game.elements;

public class Timer {
    private int time;

    public Timer(int InitialTime) {
        this.time = InitialTime;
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
