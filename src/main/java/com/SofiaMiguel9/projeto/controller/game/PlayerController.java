package com.SofiaMiguel9.projeto.controller.game;

import com.SofiaMiguel9.projeto.Game;
import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.model.Position;
import com.SofiaMiguel9.projeto.model.game.arena.Arena;

import java.io.IOException;

public class PlayerController extends GameController {


    public PlayerController(Arena arena) {
        super(arena);
    }

    public void movePlayerLeft() {
        movePlayer(getModel().getPlayer().getPosition().getLeft());
    }

    public void movePlayerRight() {
        movePlayer(getModel().getPlayer().getPosition().getRight());
    }

    public void movePlayer(Position position) {
        int width = getModel().getWidth();

        if (position.getX() > 0 && position.getX() < width - 1 && getModel().isEmpty(position)) {
            getModel().getPlayer().setPosition(position);
            getModel().decreaseTimer(1);
        }
    }



    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        if (action == GUI.ACTION.LEFT) {
            movePlayerLeft();

        }
        if (action == GUI.ACTION.RIGHT) {
            movePlayerRight();
        }
    }
}
