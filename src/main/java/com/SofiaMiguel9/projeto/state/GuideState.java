package com.SofiaMiguel9.projeto.state;

import com.SofiaMiguel9.projeto.controller.Controller;
import com.SofiaMiguel9.projeto.controller.guide.GuideController;
import com.SofiaMiguel9.projeto.model.guide.Guide;
import com.SofiaMiguel9.projeto.viewer.Viewer;
import com.SofiaMiguel9.projeto.viewer.guide.GuideViewer;
import com.SofiaMiguel9.projeto.viewer.menu.MusicPlayer;

public class GuideState extends State<Guide> {
    public GuideState() {
        super(new Guide());
        musicPlayer.playMusic("audio/menu_music.wav", true); // Toca a música
    }

    @Override
    protected Viewer<Guide> getViewer() {
        return new GuideViewer(getModel());
    }

    @Override
    protected Controller<Guide> getController() {
        return new GuideController(getModel());
    }
}