package com.SofiaMiguel9.projeto.state;

import com.SofiaMiguel9.projeto.controller.Controller;
import com.SofiaMiguel9.projeto.controller.game.ArenaController;
import com.SofiaMiguel9.projeto.model.game.arena.Arena;
import com.SofiaMiguel9.projeto.viewer.Viewer;
import com.SofiaMiguel9.projeto.viewer.game.GameViewer;

public class GameState extends State<Arena> {
    public GameState(Arena arena) {
        super(arena);
        stopMusic(); // Para a música anterior
        musicPlayer.playMusic("game_music.wav", true); // Toca a música do jogo
    }

    @Override
    protected GameViewer getViewer() {
        return new GameViewer(getModel());
    }

    @Override
    protected ArenaController getController() {
        return new ArenaController(getModel());
    }
}