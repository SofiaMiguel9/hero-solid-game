package com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.PowerUpsViewer;

import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.MissilePowerup;
import com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.FallingElementViewer;

public class MissilePowerupViewer implements FallingElementViewer<MissilePowerup> {
    @Override
    public void draw(MissilePowerup missile, GUI gui) {
        gui.drawMissilePowerUp(missile);
    }
}
