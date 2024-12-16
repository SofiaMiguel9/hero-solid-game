package com.SofiaMiguel9.projeto.model.game.elements.Factory;

import com.SofiaMiguel9.projeto.model.game.elements.Player;
import com.SofiaMiguel9.projeto.model.Position;
import com.googlecode.lanterna.graphics.TextGraphics;

public interface FallingElement {

    void update();

    Position getPosition();

    int getSpeed();

    boolean collidesWith(Player player);


    void setPosition(int x, double v);
}