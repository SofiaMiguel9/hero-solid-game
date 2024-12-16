package com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.BarriersViewer;

import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers.InvertControllerBarrier;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.FallingElement;
import com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.FallingElementViewer;

public class InvertControllerBarrierViewer implements FallingElementViewer<InvertControllerBarrier> {

    @Override
    public void draw(InvertControllerBarrier element, GUI gui) {
        gui.drawInvertControllerBarrier(element);
    }
}
