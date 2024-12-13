package com.SofiaMiguel9.projeto;

import com.SofiaMiguel9.projeto.model.game.elements.Player;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {
    @Test
    public void testMoveLeft(){
        Player player = new Player(5,1);
        player.moveLeft();
        assertEquals(4, player.getX());
    }

    @Test
    public void testMoveRight(){
        Player player = new Player(5,1);
        player.moveRight();
        assertEquals(6, player.getX());
    }




}