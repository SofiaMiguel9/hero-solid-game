package com.SofiaMiguel9.projeto.controller.guide;

import com.SofiaMiguel9.projeto.Game;
import com.SofiaMiguel9.projeto.controller.Controller;
import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.model.guide.Guide;
import com.SofiaMiguel9.projeto.model.menu.Menu;
import com.SofiaMiguel9.projeto.state.MenuState;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.gui2.TextGUI;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.TerminalFactory;

import java.io.IOException;

public class GuideController extends Controller<Guide> {

    public GuideController(Guide guide){
        super(guide);
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time){
        switch (action) {
            case SELECT:
                game.setState(new MenuState(new Menu()));
                break;
            case QUIT:
            case NONE:
            case RIGHT:
            case LEFT:
            case UP:
            case DOWN:
                break;
            default:
                break;
        }
    }

}