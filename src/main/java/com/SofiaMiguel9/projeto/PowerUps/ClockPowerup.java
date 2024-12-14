package com.SofiaMiguel9.projeto.PowerUps;

import com.SofiaMiguel9.projeto.FallingElement;
import com.SofiaMiguel9.projeto.Player;
import com.SofiaMiguel9.projeto.Powerup;
import com.SofiaMiguel9.projeto.Timer;

public class ClockPowerup extends Powerup {


    public ClockPowerup(int x, int y, int speed) {
        super(x, y, speed);
    }

    // Override the update method for specific ClockPowerup behavior
    @Override
    public void update() {

        super.update();
    }


    @Override
    public void draw() {

    }

    public void activate(Player player){
        player.getTime().increaseTime(10);
    }
}
