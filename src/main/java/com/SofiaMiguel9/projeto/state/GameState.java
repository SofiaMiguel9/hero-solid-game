package com.SofiaMiguel9.projeto.state;

import com.SofiaMiguel9.projeto.controller.Controller;
import com.SofiaMiguel9.projeto.controller.game.ArenaController;
import com.SofiaMiguel9.projeto.model.game.arena.Arena;
import com.SofiaMiguel9.projeto.viewer.Viewer;
import com.SofiaMiguel9.projeto.viewer.game.GameViewer;
import com.SofiaMiguel9.projeto.viewer.menu.MusicPlayer; // Import the MusicPlayer singleton

public class GameState extends State<Arena> {
    public GameState(Arena arena) {
        super(arena);
        // Stop the previous music and play the game music
        MusicPlayer.getInstance().stopMusic();
        MusicPlayer.getInstance().playMusic("game_music.wav", true);
    }

    @Override
    protected Viewer<Arena> getViewer() {
        return new GameViewer(getModel());
    }

    @Override
    protected Controller<Arena> getController() {
        return new ArenaController(getModel());
    }
}
