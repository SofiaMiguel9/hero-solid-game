package com.SofiaMiguel9.projeto.model.game.elements.factory.barriers;

import com.SofiaMiguel9.projeto.model.game.elements.Player;
import com.SofiaMiguel9.projeto.model.Position;
import com.SofiaMiguel9.projeto.model.game.elements.factory.FallingElement;

public class SlowDownBarrier implements FallingElement {
    @Override
    public void update() {

    }

    @Override
    public void draw() {

    }

    @Override
    public Position getPosition() {
        return null;
    }

    @Override
    public boolean CollidesWith(Player player) {
        return false;
    }
}
