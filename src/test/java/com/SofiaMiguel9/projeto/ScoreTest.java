package com.SofiaMiguel9.projeto;

import com.SofiaMiguel9.projeto.model.game.elements.Score;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ScoreTest {
    @Test
    public void testIncreaseScore(){
        Score score = new Score(10);
        score.increaseScore(5);
        assertEquals(15, score.getScore());
    }

    @Test
    public void testResetScore(){
        Score score = new Score(20);
        score.resetScore();
        assertEquals(0, score.getScore());
    }

}