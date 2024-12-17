package com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.PowerUpViewer;

import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.ClockPowerup;
import com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.FallingElementViewer;

public class ClockPowerupViewer implements FallingElementViewer<ClockPowerup> {
    @Override
    public void draw(ClockPowerup element, GUI gui) {
        gui.drawClockPowerUp(element);
    }
}
