package com.SofiaMiguel9.projeto.gui;

import com.SofiaMiguel9.projeto.model.Position;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers.SpikeBarrier;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers.WallBarrier;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.ClockPowerup;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.StarPowerup;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.ShieldPowerup;

import java.io.IOException;

public interface GUI {

    ACTION getNextAction() throws IOException;

    void refresh() throws IOException;

    void close() throws IOException;

    void clear();

    void drawText(Position position, String text, String color);

    void drawScore();

    void drawTimer();

    void drawPlayer(Position position);

    void drawWall(Position position);

    void drawWallBarrier(WallBarrier wallBarrier);

    void drawSpikeBarrier(SpikeBarrier spikeBarrier);

    void drawClockPowerUp(ClockPowerup clockPowerup);

    enum ACTION {UP, RIGHT, DOWN, LEFT, NONE, QUIT, SELECT, USE_POWERUP};



    void drawShieldPowerUp(ShieldPowerup shieldPowerup);

    enum ACTION {UP, RIGHT, DOWN, LEFT, NONE, QUIT, SELECT};
}
