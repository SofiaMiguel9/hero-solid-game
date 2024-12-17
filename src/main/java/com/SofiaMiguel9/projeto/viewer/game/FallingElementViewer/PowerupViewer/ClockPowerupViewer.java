package com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.PowerupViewer;

import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.ClockPowerup;
import com.SofiaMiguel9.projeto.viewer.game.ElementViewer.ElementViewer;

public class ClockPowerupViewer implements ElementViewer<ClockPowerup> {

    @Override
    public void draw(ClockPowerup powerup, GUI gui) {
        gui.drawText(powerup.getPosition(), "C", "#00FFFF"); // Símbolo do ClockPowerup (C) e cor ciano
    }
}
