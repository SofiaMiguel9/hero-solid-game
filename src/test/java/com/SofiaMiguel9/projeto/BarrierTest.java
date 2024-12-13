package com.SofiaMiguel9.projeto;

import com.SofiaMiguel9.projeto.model.game.elements.Player;
import com.SofiaMiguel9.projeto.model.game.elements.factory.Barrier;
import com.SofiaMiguel9.projeto.model.game.elements.factory.FallingElement;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BarrierTest {
    @Test
    public void BarrierMoves(){
        FallingElement barrier = new Barrier(1,1,1);
        barrier.update();
        assertEquals(2,barrier.getPosition().getY());
    }

    @Test
    public void BarrierDoesntHitPlayer() {
        FallingElement barrier = new Barrier(10, 25, 10);
        Player player = new Player(10, 2);
        assertEquals(false, barrier.CollidesWith(player));
    }

    @Test
    public void BarrierHitsPlayer() {
        FallingElement barrier = new Barrier(10, 25, 10);
        Player player = new Player(10, 25);
        assertEquals(true, barrier.CollidesWith(player));
    }

    @Test
    public void BarrierMovesAndHitsPlayer(){
        FallingElement barrier = new Barrier(5, 1, 1);
        barrier.update();
        Player player = new Player(5, 2);
        assertEquals(true, barrier.CollidesWith(player));
    }

    @Test
    public void BarrierMovesAndMissesPlayer(){
        FallingElement barrier = new Barrier(5, 1, 1);
        barrier.update();
        Player player = new Player(4, 2);
        assertEquals(false, barrier.CollidesWith(player));
    }


    @Test
    public void PlayerMovesLeftAndAvoidsBarrier(){
        Player player = new Player(1, 5);
        FallingElement barrier = new Barrier(1, 4, 1);
        player.moveLeft();
        barrier.update();
        assertEquals(false, barrier.CollidesWith(player));

    }

    @Test
    public void PlayerMovesLeftAndGetsHitByBarrier(){
        Player player = new Player(1, 5);
        FallingElement barrier = new Barrier(0, 4, 1);
        player.moveLeft();
        barrier.update();
        assertEquals(true, barrier.CollidesWith(player));
    }

    @Test
    public void PlayerMovesRightAndAvoidsBarrier(){
        Player player = new Player(1, 5);
        FallingElement barrier = new Barrier(1, 4, 1);
        player.moveRight();
        barrier.update();
        assertEquals(false, barrier.CollidesWith(player));
    }

    @Test
    public void PlayerMovesRightAndGetsHitByBarrier(){
        Player player = new Player(-1, 5);
        FallingElement barrier = new Barrier(0, 4, 1);
        player.moveRight();
        barrier.update();
        assertEquals(true, barrier.CollidesWith(player));
    }
}