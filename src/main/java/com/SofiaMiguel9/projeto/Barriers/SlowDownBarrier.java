package com.SofiaMiguel9.projeto.Barriers;

import com.SofiaMiguel9.projeto.FallingElement;
import com.SofiaMiguel9.projeto.Player;
import com.SofiaMiguel9.projeto.Position;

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
