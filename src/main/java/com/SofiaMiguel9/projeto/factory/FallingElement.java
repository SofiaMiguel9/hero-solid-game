package com.SofiaMiguel9.projeto.factory;

import com.SofiaMiguel9.projeto.controller.Player;
import com.SofiaMiguel9.projeto.controller.Position;

public interface FallingElement {
    void update();
    void draw();

    Position getPosition();

    boolean CollidesWith(Player player);
}
