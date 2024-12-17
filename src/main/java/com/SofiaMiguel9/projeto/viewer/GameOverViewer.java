package com.SofiaMiguel9.projeto.viewer;

import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.model.GameOver.GameOver;
import com.SofiaMiguel9.projeto.model.Position;

public class GameOverViewer extends Viewer<GameOver>{
    public GameOverViewer(GameOver gameOver){super(gameOver);}

    @Override
    protected void drawElements(GUI gui) {
        gui.drawText(new Position(20, 5), "GAME OVER!", "#FF0000");

        gui.drawText(new Position(5, 8), "YOUR SCORE:" + getModel().getScore(), "#0000FF");

        gui.drawText(new Position(5, 10), "CAN YOU DO BETTER?", "#00FF00");

        gui.drawText(new Position(5, 13), "TIP: YOU SHOULD AVOID THE BARRIERS...", "#00FF00");

        gui.drawText(new Position(10, 16), "** PRESS ENTER TO RETURN **", "#FFFFFF");
    }
}
