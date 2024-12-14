package com.SofiaMiguel9.projeto.model.game.elements;

public class Score {
    private int score;

    public Score(int score) {
        this.score = score;
    }

    public int getScore() {
        return score;
    }

    public void increaseScore(int points){
        this.score += points;
    }

    public void resetScore(){
        this.score = 0;
    }

}
