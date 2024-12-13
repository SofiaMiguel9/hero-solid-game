package com.SofiaMiguel9.projeto.model.game.elements.factory;

import com.SofiaMiguel9.projeto.model.game.elements.Player;
import com.SofiaMiguel9.projeto.model.Position;

public interface FallingElement {
    void update();
    void draw();

    Position getPosition();

    boolean CollidesWith(Player player);
}
