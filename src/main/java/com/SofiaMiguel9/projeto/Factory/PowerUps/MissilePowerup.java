package com.SofiaMiguel9.projeto.Factory.PowerUps;

import com.SofiaMiguel9.projeto.Player;
import com.SofiaMiguel9.projeto.Position;
import com.SofiaMiguel9.projeto.Factory.Powerup;

public class MissilePowerup extends Powerup {
    public MissilePowerup(int x, int y, int speed) {
        super(x, y, speed);
    }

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


    public void activate() {


    }
}
