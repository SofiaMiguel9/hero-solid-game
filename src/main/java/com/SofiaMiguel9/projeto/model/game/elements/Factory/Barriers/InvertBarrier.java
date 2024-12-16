package com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers;

import com.SofiaMiguel9.projeto.model.game.arena.Arena;
import com.SofiaMiguel9.projeto.model.Position;
import com.googlecode.lanterna.graphics.TextGraphics;

public class InvertBarrier extends Barrier {
    private Position position;
    private int speed;

    public InvertBarrier(int x, int y, int speed){
        super(x,y,speed);

    }

    @Override
    public void update() {

    }

    @Override
    public void draw(TextGraphics graphics){

    }

    @Override
    public void applyEffects(Arena arena) {
        arena.getTimer().decreaseTime(5);


    }


}
