package com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.BarriersViewer;

import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers.WallBarrier;
import com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.FallingElementViewer;

public class WallBarrierViewer implements FallingElementViewer<WallBarrier> {
    @Override
    public void draw(WallBarrier wallBarrier, GUI gui) {
        gui.drawWallBarrier(wallBarrier);

    }
}
