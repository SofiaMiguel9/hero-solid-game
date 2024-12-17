package com.SofiaMiguel9.projeto.viewer.menu;

import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.model.Position;
import com.SofiaMiguel9.projeto.model.menu.Menu;
import com.SofiaMiguel9.projeto.viewer.Viewer;

public class MenuViewer extends Viewer<Menu> {
    public MenuViewer(Menu menu) {super(menu);}


    @Override
    protected void drawElements(GUI gui) {
        gui.drawText(new Position(8,2), "********** SOLTEM A PAREDE! **********", "#FF0000");
        gui.drawText(new Position(18, 5), "***** MENU *****", "#006400");

        for (int i = 0; i < getModel().getNumberEntries(); i++){
            gui.drawText(new Position(21, 9+i),
                    getModel().getEntry(i),
                    getModel().isSelected(i) ? "#008000" : "#FFFFFF" );
        }

    }

}
