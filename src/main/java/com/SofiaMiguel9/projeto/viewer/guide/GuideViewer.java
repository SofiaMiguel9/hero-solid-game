package com.SofiaMiguel9.projeto.viewer.guide;

import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.model.Position;
import com.SofiaMiguel9.projeto.model.guide.Guide;
import com.SofiaMiguel9.projeto.viewer.Viewer;

public class GuideViewer extends Viewer<Guide> {

    public GuideViewer(Guide guide) {super(guide);}

    @Override
    protected void drawElements(GUI gui) {


        gui.drawText(new Position(1, 3), "GUIDE", "#FFFF00");

        for (int i = 0; i < getModel().getNumberEntries(); i++) {

            gui.drawText(new Position(1, 5 + i),

                    getModel().getEntry(i),

                    "#008000");

        }


        gui.drawText(new Position(10, 12), "PRESS ENTER TO RETURN", "#FFFFFF");

    }
}
