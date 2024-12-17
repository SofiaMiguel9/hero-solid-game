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
        }
    }



    @Override
    public void step(Game game, GUI.ACTION action, long time) {
        // Handle control inversion timer in Arena
        if (getModel().getInvertTimer() > 0) {
            getModel().decreaseInvertTimer(time);
        }

        // If controls are inverted, swap the left and right actions
        if (getModel().isControlInverted()) {
            if (action == GUI.ACTION.LEFT) {
                movePlayerRight();  // Inverted controls: left -> right
            } else if (action == GUI.ACTION.RIGHT) {
                movePlayerLeft();  // Inverted controls: right -> left
            }
        } else {
            // Normal control behavior
            if (action == GUI.ACTION.LEFT) {
                movePlayerLeft();
            } else if (action == GUI.ACTION.RIGHT) {
                movePlayerRight();
            }
        }
    }
}
