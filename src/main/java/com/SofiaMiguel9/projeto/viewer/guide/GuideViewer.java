package com.SofiaMiguel9.projeto.viewer.guide;

import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.model.Position;
import com.SofiaMiguel9.projeto.model.guide.Guide;
import com.SofiaMiguel9.projeto.viewer.Viewer;

public class GuideViewer extends Viewer<Guide> {

    public GuideViewer(Guide guide) {super(guide);}

    @Override
    protected void drawElements(GUI gui) {


        gui.drawText(new Position(3, 1), "GUIDE", "#FFFF00");

        gui.drawText(new Position(3, 3), "PRESS <- OR -> TO MOVE", "#00FF00");
        gui.drawText(new Position(3, 4), "AVOID GETTING HIT BY BARRIERS!", "#00FF00");
        gui.drawText(new Position(3, 5), "IF THE TIMER REACHES ZERO, YOU LOSE... ", "#00FF00");
        gui.drawText(new Position(3, 6), "PICK UP POWERUPS TO GAIN ADVANTAGES ", "#00FF00");
        gui.drawText(new Position(3, 7), "AVOID BARRIERS TO INCREASE YOUR TIMER ", "#00FF00");
        gui.drawText(new Position(3, 8), "GOOD LUCK! :) ", "#00FF00");

        gui.drawText(new Position(3, 10), "POWERUPS/BARRIERS", "#FFFF00");
        gui.drawText(new Position(3, 12), "S", "#1245A8");
        gui.drawText(new Position(3, 13), "C", "#00FFFF");
        gui.drawText(new Position(3, 14), "!", "#FFFF00");
        gui.drawText(new Position(5, 12), "SHIELD- GAIN IMMUNITY FOR A LIMITED TIME", "#00FF00");
        gui.drawText(new Position(5, 13), "CLOCK- TIME GETS INCREASED ", "#00FF00");
        gui.drawText(new Position(5, 14), "SUPER- GIVES YOU SCORE,SHIELD AND MORE TIME", "#00FF00");

        gui.drawText(new Position(3, 16), "-", "#FFFFFF");
        gui.drawText(new Position(3, 17), "*", "#FF0000");
        gui.drawText(new Position(3, 18), "~", "#7F00FF");
        gui.drawText(new Position(5, 16), "NORMAL BARRIER", "#00FF00");
        gui.drawText(new Position(5, 17), "SPIKE BARRIER- DECREASES YOUR TIME A LOT", "#00FF00");
        gui.drawText(new Position(5, 18), "CRAZY BARRIER- INVERTS YOUR MOVEMENT", "#00FF00");


        gui.drawText(new Position(10, 20), "** PRESS ENTER TO RETURN **", "#FFFFFF");

    }
}
