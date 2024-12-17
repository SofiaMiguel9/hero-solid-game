package com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.PowerUpsViewer;

import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.SlowmoPowerup;
import com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.FallingElementViewer;

public class SlowmoPowerupViewer implements FallingElementViewer<SlowmoPowerup> {

    @Override
    public void draw(SlowmoPowerup element, GUI gui) {
        gui.drawSlowmoPowerUp(element);
    }
}
