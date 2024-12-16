package com.SofiaMiguel9.projeto.model.game.arena;

import com.SofiaMiguel9.projeto.model.Position;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers.WallBarrier;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.FallingElement;
import com.SofiaMiguel9.projeto.model.game.elements.Player;
import com.SofiaMiguel9.projeto.model.game.elements.Wall;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public abstract class ArenaBuilder {
    public Arena createArena() {
        Arena arena = new Arena(getWidth(), getHeight(), getInitialTimer(), getInitialScore());

        arena.setPlayer(createPlayer());
        arena.setWalls(createWalls());


        return arena;
    }


    protected abstract int getWidth();

    protected abstract int getHeight();

    protected abstract Player createPlayer();

    protected abstract List<Wall> createWalls();

    protected abstract int getInitialScore();

    protected abstract int getInitialTimer();

    protected abstract void spawnWallBarrier();

    protected abstract void updateFallingElements();

}
