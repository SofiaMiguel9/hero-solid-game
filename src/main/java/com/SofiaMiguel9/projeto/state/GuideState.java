package com.SofiaMiguel9.projeto.state;

import com.SofiaMiguel9.projeto.controller.Controller;
import com.SofiaMiguel9.projeto.controller.guide.GuideController;
import com.SofiaMiguel9.projeto.model.guide.Guide;
import com.SofiaMiguel9.projeto.viewer.Viewer;
import com.SofiaMiguel9.projeto.viewer.guide.GuideViewer;
import com.SofiaMiguel9.projeto.viewer.menu.MusicPlayer; // Import the MusicPlayer singleton

public class GuideState extends State<Guide> {
    public GuideState(Guide guide) {
        super(guide);
        // Stop any currently playing music and play the guide background music
        MusicPlayer.getInstance().stopMusic();
        MusicPlayer.getInstance().playMusic("menu_music.wav", true); // Replace with your guide music file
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
