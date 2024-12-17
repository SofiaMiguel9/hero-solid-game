package com.SofiaMiguel9.projeto.viewer.guide;

import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.model.Position;
import com.SofiaMiguel9.projeto.model.guide.Guide;
import com.SofiaMiguel9.projeto.viewer.Viewer;

public class GuideViewer extends Viewer<Guide> {

    public GuideViewer(Guide guide) {super(guide);}

    @Override
    protected void drawElements(GUI gui) {


        gui.drawText(new Position(3, 3), "GUIDE", "#FFFF00");

        gui.drawText(new Position(3, 5), "PRESS <- OR -> TO MOVE", "#00FF00");
        gui.drawText(new Position(3, 6), "AVOID GETTING HIT BY BARRIERS!", "#00FF00");
        gui.drawText(new Position(3, 7), "IF THE TIMER REACHES ZERO, YOU LOSE... ", "#00FF00");
        gui.drawText(new Position(3, 8), "PICK UP POWERUPS TO GAIN ADVANTAGES ", "#00FF00");
        gui.drawText(new Position(3, 9), "AVOID BARRIERS TO INCREASE YOUR TIMER ", "#00FF00");
        gui.drawText(new Position(3, 11), "GOOD LUCK! :) ", "#00FF00");

        gui.drawText(new Position(10, 14), "** PRESS ENTER TO RETURN **", "#FFFFFF");

    }
}
