package com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.PowerUpsViewer;

import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.ShieldPowerup;
import com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.FallingElementViewer;

public class ShieldPowerupViewer implements FallingElementViewer<ShieldPowerup> {
    @Override
    public void draw(ShieldPowerup element, GUI gui) {
        gui.drawShieldPowerUp(element);
    }
}
