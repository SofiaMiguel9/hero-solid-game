package com.SofiaMiguel9.projeto.model.game.elements;

import com.SofiaMiguel9.projeto.model.game.elements.Factory.FallingElement;
import com.SofiaMiguel9.projeto.model.Position;

public class Player extends Element{
    private int score;
    private int timer;

    public Player(int x, int y) {
        super(x,y);
        this.score = 0;
        this.timer = 40;
    }

    public boolean collidesWith(FallingElement element) {
        return element.collidesWith(this);
    }


    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public int getTimer() {
        return timer;
    }

    public void setTimer(int timer) {
        this.timer = timer;
    }
}