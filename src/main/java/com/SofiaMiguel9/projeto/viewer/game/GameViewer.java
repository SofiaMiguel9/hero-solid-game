package com.SofiaMiguel9.projeto.viewer.game;

import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.model.Position;
import com.SofiaMiguel9.projeto.model.game.arena.Arena;
import com.SofiaMiguel9.projeto.model.game.elements.Element;
import com.SofiaMiguel9.projeto.model.game.elements.Player;
import com.SofiaMiguel9.projeto.viewer.Viewer;

import java.util.List;

public class GameViewer extends  Viewer<Arena>{
    public GameViewer(Arena arena) {
        super(arena);
    }

    @Override
    protected void drawElements(GUI gui) {
        drawElements(gui, getModel().getWalls(), new WallViewer());
        drawElement(gui, getModel().getPlayer(), new PlayerViewer());
        drawElement(gui, getModel().getPlayer(), new TimerViewer());
        drawElement(gui, getModel().getPlayer(), new ScoreViewer());

        gui.drawText(new Position(22 ,7), "TIMER:" + getModel().getPlayer().getTimer(), "#0000FF");

        gui.drawText(new Position(22 ,2), "SCORE:" + getModel().getPlayer().getScore(), "#0000FF");

    }

    private <T extends Element> void drawElements(GUI gui, List<T> elements, ElementViewer<T> viewer) {
        for (T element : elements)
            drawElement(gui, element, viewer);
    }

    private <T extends Element> void drawElement(GUI gui, T element, ElementViewer<T> viewer) {
        viewer.draw(element, gui);
    }
}
