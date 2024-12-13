package com.SofiaMiguel9.projeto.factory.barriers;

import com.SofiaMiguel9.projeto.controller.Player;
import com.SofiaMiguel9.projeto.controller.Position;
import com.SofiaMiguel9.projeto.factory.Barrier;
import com.SofiaMiguel9.projeto.factory.FallingElement;

public class SpikeBarrier implements FallingElement {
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
