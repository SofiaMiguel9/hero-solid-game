package com.SofiaMiguel9.projeto.Factory;

import com.SofiaMiguel9.projeto.Player;
import com.SofiaMiguel9.projeto.Position;

public interface FallingElement {
    void update();
    void draw();

    Position getPosition();

    int getSpeed();

    boolean CollidesWith(Player player);
}
