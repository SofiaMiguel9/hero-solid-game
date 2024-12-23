package com.SofiaMiguel9.projeto.controller.menu;

import com.SofiaMiguel9.projeto.Game;
import com.SofiaMiguel9.projeto.controller.Controller;
import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.model.game.arena.LoaderArenaBuilder;
import com.SofiaMiguel9.projeto.model.guide.Guide;
import com.SofiaMiguel9.projeto.model.menu.Menu;
import com.SofiaMiguel9.projeto.state.GameState;
import com.SofiaMiguel9.projeto.state.GuideState;

import java.io.IOException;

public class MenuController extends Controller<Menu> {
    public MenuController(Menu menu) {
        super(menu);
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        switch (action) {
            case UP:
                getModel().previousEntry();
                break;
            case DOWN:
                getModel().nextEntry();
                break;
            case SELECT:
                if (getModel().isSelectedExit()) {
                    game.setState(null);
                }
                if (getModel().isSelectedGuide()) {
                    game.setState(new GuideState(new Guide()));
                }
                if (getModel().isSelectedStart()) {
                    game.setState(new GameState(new LoaderArenaBuilder(20,17).createArena()));
                }
                break;
            case LEFT:
            case RIGHT:
            case QUIT:
                break;
            default:
                break;
        }

    }
}