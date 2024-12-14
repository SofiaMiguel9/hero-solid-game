package com.SofiaMiguel9.projeto;

import com.SofiaMiguel9.projeto.model.game.elements.Factory.FallingElement;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.Powerup;
import com.SofiaMiguel9.projeto.model.game.elements.Player;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PowerupTest {
    @Test
    public void PowerupMoves(){
        FallingElement powerup = new Powerup(1,1,1);
        powerup.update();
        assertEquals(2,powerup.getPosition().getY());
    }
    @Test
    public void PowerupDoesntHitPlayer() {
        FallingElement powerup = new Powerup(10, 25, 10);
        Player player = new Player(10, 2);
        assertEquals(false, powerup.CollidesWith(player));
    }

    @Test
    public void PowerupHitsPlayer() {
        FallingElement powerup = new Powerup(10, 25, 10);
        Player player = new Player(10, 25);
        assertEquals(true, powerup.CollidesWith(player));
    }

    @Test
    public void PowerupMovesAndHitsPlayer(){
        FallingElement powerup = new Powerup(5, 1, 1);
        powerup.update();
        Player player = new Player(5, 2);
        assertEquals(true, powerup.CollidesWith(player));
    }

    @Test
    public void PowerupMovesAndMissesPlayer(){
        FallingElement powerup = new Powerup(5, 1, 1);
        powerup.update();
        Player player = new Player(4, 2);
        assertEquals(false, powerup.CollidesWith(player));
    }




}