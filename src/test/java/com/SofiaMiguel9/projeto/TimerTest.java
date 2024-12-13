package com.SofiaMiguel9.projeto;

import com.SofiaMiguel9.projeto.model.game.elements.Player;
import com.SofiaMiguel9.projeto.controller.Timer;
import com.SofiaMiguel9.projeto.model.game.elements.factory.Barrier;
import com.SofiaMiguel9.projeto.model.game.elements.factory.FallingElement;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TimerTest {
    @Test
    public void TimeDecreasing(){
        Timer time = new Timer(60);
        time.decreaseTime(5);
        assertEquals(55, time.getRemainingTime());
    }

    @Test
    public void TimeIsNotUp(){
        Timer time = new Timer(50);
        assertEquals(false, time.isTimeFinished());
    }

    @Test
    public void TimeIsUp() {
        Timer time = new Timer(0);
        assertEquals(true, time.isTimeFinished());
    }

    @Test
    public void PlayerAvoidsBarrierAndTimeIncreases(){
        Timer time = new Timer(40);
        Player player = new Player(5, 0);
        FallingElement barrier = new Barrier(1, 0,3);
        if (!barrier.CollidesWith(player)){
            time.increaseTime(5);
        }
        assertEquals(45, time.getRemainingTime());
    }

    @Test
    public void PlayerGetsHitbyBarrierAndTimeDecreases(){
        Timer time = new Timer(40);
        Player player = new Player(5, 0);
        FallingElement barrier = new Barrier(5, 0,1);
        if (barrier.CollidesWith(player)){
            time.decreaseTime(5);
        }
        assertEquals(35, time.getRemainingTime());
    }

}