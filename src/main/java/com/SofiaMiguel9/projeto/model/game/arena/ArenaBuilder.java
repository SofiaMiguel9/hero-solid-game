package com.SofiaMiguel9.projeto.model.game.arena;


import com.SofiaMiguel9.projeto.model.game.elements.Player;
import com.SofiaMiguel9.projeto.model.game.elements.Score;
import com.SofiaMiguel9.projeto.model.game.elements.Timer;
import com.SofiaMiguel9.projeto.model.game.elements.Wall;

import java.util.List;

public abstract class ArenaBuilder {
    public Arena createArena(){
        Arena arena = new Arena(getWidth(), getHeight());

        arena.setPlayer(createPlayer());
        arena.setTimer(createTimer());
        arena.setScore(createScore());
        arena.setWalls(createWalls());

        return arena;
    }


    protected abstract int getWidth();

    protected abstract int getHeight();

    protected abstract Player createPlayer();

    protected abstract Timer createTimer();

    protected abstract Score createScore();

    protected abstract List<Wall> createWalls();
}
