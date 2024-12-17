package com.SofiaMiguel9.projeto.state;

import com.SofiaMiguel9.projeto.Game;
import com.SofiaMiguel9.projeto.controller.Controller;
import com.SofiaMiguel9.projeto.controller.GameOver.GameOverController;
import com.SofiaMiguel9.projeto.model.GameOver.GameOver;
import com.SofiaMiguel9.projeto.viewer.GameOverViewer;
import com.SofiaMiguel9.projeto.viewer.Viewer;
import com.SofiaMiguel9.projeto.viewer.menu.MenuViewer;

public class GameOverState extends State<GameOver> {


    public GameOverState(GameOver model) {
        super(model);
    }

    @Override
    protected Viewer<GameOver> getViewer() {
        return new GameOverViewer(getModel());
    }

    @Override
    protected Controller<GameOver> getController() {
        return new GameOverController(getModel());
    }
}
