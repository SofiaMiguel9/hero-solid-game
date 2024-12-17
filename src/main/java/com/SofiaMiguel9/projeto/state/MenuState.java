package com.SofiaMiguel9.projeto.state;

import com.SofiaMiguel9.projeto.controller.Controller;
import com.SofiaMiguel9.projeto.controller.menu.MenuController;
import com.SofiaMiguel9.projeto.model.menu.Menu;
import com.SofiaMiguel9.projeto.viewer.Viewer;
import com.SofiaMiguel9.projeto.viewer.menu.MenuViewer;

public class MenuState extends State<Menu> {
    public MenuState(Menu menu) {
        super(menu);
        stopMusic(); // Garante que a música anterior pare
        musicPlayer.playMusic("menu_music.wav", true); // Toca a música do menu
    }

    @Override
    protected MenuViewer getViewer() {
        return new MenuViewer(getModel());
    }

    @Override
    protected MenuController getController() {
        return new MenuController(getModel());
    }
}