package com.SofiaMiguel9.projeto.controller.game;

import com.SofiaMiguel9.projeto.Game;
import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.model.game.arena.Arena;
import com.SofiaMiguel9.projeto.model.menu.Menu;
import com.SofiaMiguel9.projeto.state.MenuState;

import java.io.IOException;

public class ArenaController extends GameController {
    private final PlayerController playerController;

    public ArenaController(Arena arena) {
        super(arena);
        this.playerController = new PlayerController(arena);
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        if (action == GUI.ACTION.QUIT || getModel().getTimer() == 0){
            game.setState(new MenuState(new Menu()));
        }
        else{
            playerController.step(game, action, time);
        }

    }
}
