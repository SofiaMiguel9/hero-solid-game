package com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.PowerUpsViewer;

import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.StarPowerup;
import com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.FallingElementViewer;

public class StarPowerupViewer implements FallingElementViewer<StarPowerup> {
    @Override
    public void draw(StarPowerup element, GUI gui) {
        gui.drawStarPowerUp(element);
    }
}
