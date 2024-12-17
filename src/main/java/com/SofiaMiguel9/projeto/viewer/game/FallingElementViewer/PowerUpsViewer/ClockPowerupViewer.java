package com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.PowerUpsViewer;

import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.FallingElementViewer;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.ClockPowerup;

public class ClockPowerupViewer implements FallingElementViewer<ClockPowerup> {

    @Override
    public void draw(ClockPowerup clockPowerup, GUI gui) {
        gui.drawClockPowerUp(clockPowerup);
    }
}
