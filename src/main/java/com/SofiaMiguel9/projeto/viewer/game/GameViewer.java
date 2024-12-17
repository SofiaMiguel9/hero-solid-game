package com.SofiaMiguel9.projeto.viewer.game;

import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.model.Position;
import com.SofiaMiguel9.projeto.model.game.arena.Arena;
import com.SofiaMiguel9.projeto.model.game.elements.Element;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.FallingElement;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers.SpikeBarrier;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers.WallBarrier;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.ClockPowerup;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.MissilePowerup;
import com.SofiaMiguel9.projeto.viewer.Viewer;
import com.SofiaMiguel9.projeto.viewer.game.ElementViewer.ElementViewer;
import com.SofiaMiguel9.projeto.viewer.game.ElementViewer.PlayerViewer;
import com.SofiaMiguel9.projeto.viewer.game.ElementViewer.WallViewer;
import com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.BarriersViewer.SpikeBarrierViewer;
import com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.BarriersViewer.WallBarrierViewer;
import com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.PowerupViewer.ClockPowerupViewer;
import com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.PowerupViewer.MissilePowerupViewer;

import java.util.List;

public class GameViewer extends Viewer<Arena> {
    public GameViewer(Arena arena) {
        super(arena);
    }

    @Override
    protected void drawElements(GUI gui) {
        // Desenha as paredes
        drawElements(gui, getModel().getWalls(), new WallViewer());

        // Desenha o jogador
        drawElement(gui, getModel().getPlayer(), new PlayerViewer());

        // Desenha elementos em queda
        for (FallingElement fallingElement : getModel().getFallingElementList()) {
            if (fallingElement instanceof WallBarrier) {
                new WallBarrierViewer().draw((WallBarrier) fallingElement, gui);
            } else if (fallingElement instanceof SpikeBarrier) {
                new SpikeBarrierViewer().draw((SpikeBarrier) fallingElement, gui);
            } else if (fallingElement instanceof ClockPowerup) {
                new ClockPowerupViewer().draw((ClockPowerup) fallingElement, gui);
            } else if (fallingElement instanceof MissilePowerup) {
                new MissilePowerupViewer().draw((MissilePowerup) fallingElement, gui);
            }
        }

        // Desenha o timer e o score
        gui.drawText(new Position(22, 7), "TIMER:" + getModel().getTimer(), "#0000FF");
        gui.drawText(new Position(22, 2), "SCORE:" + getModel().getScore(), "#0000FF");
    }

    // Métodos genéricos corrigidos
    private <T extends Element> void drawElements(GUI gui, List<T> elements, ElementViewer<T> viewer) {
        for (T element : elements) {
            drawElement(gui, element, viewer);
        }
    }

    private <T extends Element> void drawElement(GUI gui, T element, ElementViewer<T> viewer) {
        viewer.draw(element, gui);
    }
}
