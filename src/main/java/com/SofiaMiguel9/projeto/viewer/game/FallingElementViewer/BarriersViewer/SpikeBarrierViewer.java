package com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.BarriersViewer;

import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers.SpikeBarrier;
import com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.FallingElementViewer;

public class SpikeBarrierViewer implements FallingElementViewer<SpikeBarrier> {
    @Override
    public void draw(SpikeBarrier element, GUI gui) {
        gui.drawSpikeBarrier(element);
    }
}
