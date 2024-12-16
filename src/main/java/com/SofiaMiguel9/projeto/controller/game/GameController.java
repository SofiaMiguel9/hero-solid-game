package com.SofiaMiguel9.projeto.controller.game;

import com.SofiaMiguel9.projeto.Game;
import com.SofiaMiguel9.projeto.controller.Controller;
import com.SofiaMiguel9.projeto.model.game.arena.Arena;

public abstract class GameController extends Controller<Arena> {
    public GameController(Arena arena){ super(arena);}

}
