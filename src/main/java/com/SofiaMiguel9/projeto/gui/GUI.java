package com.SofiaMiguel9.projeto.gui;


import com.SofiaMiguel9.projeto.model.Position;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers.InvertControllerBarrier;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers.SpikeBarrier;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers.WallBarrier;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.ClockPowerup;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.MissilePowerup;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.SlowmoPowerup;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.StarPowerup;
import com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.PowerUpsViewer.ClockPowerupViewer;
import com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.PowerUpsViewer.MissilePowerupViewer;

import java.io.IOException;

public interface GUI {

    ACTION getNextAction() throws IOException;

    void refresh() throws IOException;

    void close() throws IOException;

    void clear();

    void drawText(Position position, String text, String color);


    void drawPlayer(Position position);


    void drawWall(Position position);

    void drawWallBarrier(WallBarrier wallBarrier);

    void drawSpikeBarrier(SpikeBarrier spikeBarrier);

    void drawInvertControllerBarrier(InvertControllerBarrier invertControllerBarrier);

    void drawClockPowerUp(ClockPowerup clockPowerup);

    void drawMissilePowerUp(MissilePowerup missilePowerup);

    void drawStarPowerUp(StarPowerup starPowerup);

    void drawSlowmoPowerUp(SlowmoPowerup slowmoPowerup);


    enum ACTION {UP, RIGHT, DOWN, LEFT, NONE, QUIT, SELECT};



}
