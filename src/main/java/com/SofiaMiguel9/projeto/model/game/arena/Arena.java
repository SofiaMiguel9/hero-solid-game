package com.SofiaMiguel9.projeto.model.game.arena;

import com.SofiaMiguel9.projeto.model.game.elements.Player;
import com.SofiaMiguel9.projeto.model.game.elements.Score;
import com.SofiaMiguel9.projeto.model.game.elements.Timer;

public class Arena {
     int width;
     int height;
     private Player player;
     private Timer timer;
     private Score score;


    public Arena(int width, int height, Player player, Timer timer, Score score) {
        this.width = width;
        this.height = height;
        this.player = new Player(5,5);
        this.timer = new Timer(30);
        this.score = new Score(0);
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }

    public Timer getTimer() {
        return timer;
    }

    public Score getScore() {
        return score;
    }

}
