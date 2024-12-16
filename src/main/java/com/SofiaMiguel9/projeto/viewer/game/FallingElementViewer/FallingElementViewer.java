package com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer;

import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.FallingElement;

public interface FallingElementViewer<T extends FallingElement> {
    void draw(T element, GUI gui);
}
