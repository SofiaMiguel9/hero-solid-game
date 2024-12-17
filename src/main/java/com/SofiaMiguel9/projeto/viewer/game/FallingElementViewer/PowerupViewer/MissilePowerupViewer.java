package com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.PowerupViewer;

import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.MissilePowerup;
import com.SofiaMiguel9.projeto.viewer.game.ElementViewer.ElementViewer;

public class MissilePowerupViewer implements ElementViewer<MissilePowerup> {

    @Override
    public void draw(MissilePowerup powerup, GUI gui) {
        gui.drawText(powerup.getPosition(), "M", "#FF0000"); // Desenha o míssil com cor vermelha
    }
}
