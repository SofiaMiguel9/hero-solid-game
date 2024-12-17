package com.SofiaMiguel9.projeto.state;

import com.SofiaMiguel9.projeto.controller.Controller;
import com.SofiaMiguel9.projeto.controller.menu.MenuController;
import com.SofiaMiguel9.projeto.model.menu.Menu;
import com.SofiaMiguel9.projeto.viewer.Viewer;
import com.SofiaMiguel9.projeto.viewer.menu.MenuViewer;
import com.SofiaMiguel9.projeto.viewer.menu.MusicPlayer; // Import MusicPlayer

public class MenuState extends State<Menu> {
    public MenuState(Menu menu) {
        super(menu);
        // Stop any previously playing music and start the menu music
        MusicPlayer.getInstance().stopMusic();
        MusicPlayer.getInstance().playMusic("menu_music.wav", true);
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
