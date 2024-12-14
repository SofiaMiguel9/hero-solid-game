package com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps;

import com.SofiaMiguel9.projeto.model.game.arena.Arena;
import com.SofiaMiguel9.projeto.model.Position;
import com.googlecode.lanterna.graphics.TextGraphics;

public class SlowmoPowerup extends Powerup {
    private Position position;
    private int speed;

    public SlowmoPowerup(int x, int y, int speed){
        super(x,y,speed);
    }

    @Override
    public void draw(TextGraphics graphics) {

    }

    @Override
    public void applyEffects(Arena arena) {


    }


}
