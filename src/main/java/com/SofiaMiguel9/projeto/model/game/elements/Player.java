package com.SofiaMiguel9.projeto.model.game.elements;

import com.SofiaMiguel9.projeto.model.game.elements.Factory.FallingElement;
import com.SofiaMiguel9.projeto.model.Position;

public class Player extends Element{


    public Player(int x, int y) {
        super(x,y);
    }

    public boolean collidesWith(FallingElement element) {
        return element.collidesWith(this);
    }
}