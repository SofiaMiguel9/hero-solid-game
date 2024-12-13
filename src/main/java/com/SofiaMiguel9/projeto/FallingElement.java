package com.SofiaMiguel9.projeto;

public interface FallingElement {
    void update();
    void draw();

    Position getPosition();

    boolean CollidesWith(Player player);
}
