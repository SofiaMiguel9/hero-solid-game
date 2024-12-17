package com.SofiaMiguel9.projeto.viewer.game;

import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.model.Position;
import com.SofiaMiguel9.projeto.model.game.arena.Arena;
import com.SofiaMiguel9.projeto.model.game.elements.Element;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers.InvertControllerBarrier;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers.SpikeBarrier;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers.WallBarrier;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.FallingElement;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.ClockPowerup;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.MissilePowerup;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.SlowmoPowerup;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.StarPowerup;
import com.SofiaMiguel9.projeto.viewer.Viewer;
import com.SofiaMiguel9.projeto.viewer.game.ElementViewer.ElementViewer;
import com.SofiaMiguel9.projeto.viewer.game.ElementViewer.PlayerViewer;
import com.SofiaMiguel9.projeto.viewer.game.ElementViewer.WallViewer;
import com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.BarriersViewer.InvertControllerBarrierViewer;
import com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.BarriersViewer.SpikeBarrierViewer;
import com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.BarriersViewer.WallBarrierViewer;
import com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.FallingElementViewer;
import com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.PowerUpsViewer.ClockPowerupViewer;
import com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.PowerUpsViewer.MissilePowerupViewer;
import com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.PowerUpsViewer.SlowmoPowerupViewer;
import com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.PowerUpsViewer.StarPowerupViewer;

import java.util.List;

public class GameViewer extends  Viewer<Arena> {
    public GameViewer(Arena arena) {
        super(arena);
    }

    @Override
    protected void drawElements(GUI gui) {
        // Draw walls with WallViewer
        drawElements(gui, getModel().getWalls(), new WallViewer());
        // Draw player with PlayerViewer
        drawElement(gui, getModel().getPlayer(), new PlayerViewer());

        // Draw each falling element
        for (FallingElement fallingElement : getModel().getFallingElementList()) {
            if (fallingElement instanceof WallBarrier) {
                // Use WallBarrierViewer for WallBarrier
                drawWallBarrier(gui, (WallBarrier) fallingElement);
            } else if (fallingElement instanceof SpikeBarrier) {
                // Use SpikeBarrierViewer for SpikeBarrier
                drawSpikeBarrier(gui, (SpikeBarrier) fallingElement);

            } else if (fallingElement instanceof InvertControllerBarrier) {
                drawInvertControllerBarrier(gui, (InvertControllerBarrier) fallingElement);

            } else if (fallingElement instanceof MissilePowerup){
                drawMissilePowerup(gui, (MissilePowerup) fallingElement);

            } else if (fallingElement instanceof ClockPowerup){
                drawClockPowerup(gui, (ClockPowerup) fallingElement);

            } else if (fallingElement instanceof SlowmoPowerup){
                drawSlowmoPowerup(gui, (SlowmoPowerup) fallingElement);

            } else if (fallingElement instanceof StarPowerup){
                drawStarPowerup(gui, (StarPowerup) fallingElement);
            }
            // Add more cases for other FallingElement types if necessary
        }

        // Draw timer and score
        gui.drawText(new Position(22, 7), "TIMER:" + getModel().getTimer(), "#0000FF");
        gui.drawText(new Position(22, 2), "SCORE:" + getModel().getScore(), "#0000FF");
    }

    // Specialized method for WallBarrier elements
    private void drawWallBarrier(GUI gui, WallBarrier wallBarrier) {
        new WallBarrierViewer().draw(wallBarrier, gui);
    }

    private void drawSpikeBarrier(GUI gui, SpikeBarrier spikeBarrier) {
        new SpikeBarrierViewer().draw(spikeBarrier, gui);
    }

    private void drawInvertControllerBarrier(GUI gui, InvertControllerBarrier invertControllerBarrier){
        new InvertControllerBarrierViewer().draw(invertControllerBarrier, gui);
    }

    private void drawClockPowerup(GUI gui, ClockPowerup clockPowerup){
        new ClockPowerupViewer().draw(clockPowerup,gui);
    }

    private void drawMissilePowerup(GUI gui, MissilePowerup missilePowerup){
        new MissilePowerupViewer().draw(missilePowerup,gui);
    }

    private void drawSlowmoPowerup(GUI gui, SlowmoPowerup slowmoPowerup){
        new SlowmoPowerupViewer().draw(slowmoPowerup,gui);
    }

    private void drawStarPowerup(GUI gui, StarPowerup starPowerup){
        new StarPowerupViewer().draw(starPowerup,gui);
    }




    // General method for drawing elements (for other types)
    private <T extends Element> void drawElements(GUI gui, List<T> elements, ElementViewer<T> viewer) {
        for (T element : elements)
            drawElement(gui, element, viewer);
    }

    // Generalized method to draw individual elements with their corresponding viewer
    private <T extends Element> void drawElement(GUI gui, T element, ElementViewer<T> viewer) {
        viewer.draw(element, gui);
    }
}