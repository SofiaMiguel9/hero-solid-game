package com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps;

import com.SofiaMiguel9.projeto.model.game.arena.Arena;
import com.SofiaMiguel9.projeto.model.Position;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.FallingElement;
import com.SofiaMiguel9.projeto.model.game.elements.Player;
import com.googlecode.lanterna.graphics.TextGraphics;

public class SlowmoPowerup implements FallingElement {


    @Override
    public void update() {

    }



    @Override
    public Position getPosition() {
        return null;
    }

    @Override
    public int getSpeed() {
        return 0;
    }

    @Override
    public boolean collidesWith(Player player) {
        return false;
    }

    @Override
    public void setPosition(int x, double v) {

    }
}
