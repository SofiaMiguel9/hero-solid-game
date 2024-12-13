package com.SofiaMiguel9.projeto.controller;

import com.SofiaMiguel9.projeto.Application;
import com.SofiaMiguel9.projeto.GuideState;
import com.SofiaMiguel9.projeto.state.MainMenu;
import com.SofiaMiguel9.projeto.GUI;


public class MainMenuController extends State {
    private final MainMenu mainMenu;

    public MainMenuController(MainMenu mainMenu) {
        this.mainMenu = mainMenu;
    }

    public void step(Application game, GUI.ACTION action) {
        switch (action) {
            case UP:
                mainMenu.previousEntry();
                break;
            case DOWN:
                mainMenu.nextEntry();
                break;
            case SELECT:
                if (mainMenu.isSelectedStart()) {
                    game.setState(new RunningGameState());
                } else if (mainMenu.isSelectedGuide()) {
                    game.setState(new GuideState());
                } else if (mainMenu.isSelectedExit()) {
                    game.setState(null);
                }
                break;
        }
    }
}
