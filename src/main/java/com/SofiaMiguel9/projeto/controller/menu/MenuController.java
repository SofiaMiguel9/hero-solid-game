package com.SofiaMiguel9.projeto.controller.menu;

import com.SofiaMiguel9.projeto.Game;
import com.SofiaMiguel9.projeto.controller.Controller;
import com.SofiaMiguel9.projeto.model.menu.Menu;
import com.SofiaMiguel9.projeto.state.GameState;
import com.SofiaMiguel9.projeto.state.GuideState;
import com.SofiaMiguel9.projeto.model.game.arena.Arena;
import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.viewer.menu.MusicPlayer;

import java.io.IOException;

public class MenuController extends Controller<Menu> {
    private final MusicPlayer musicPlayer; // Instância de MusicPlayer

    public MenuController(Menu menu) {
        super(menu);
        this.musicPlayer = MusicPlayer.getInstance(); // Usa o singleton MusicPlayer

    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        if (action == GUI.ACTION.UP) {
            getModel().previousEntry();
        } else if (action == GUI.ACTION.DOWN) {
            getModel().nextEntry();
        } else if (action == GUI.ACTION.SELECT) {
            if (getModel().isSelectedStart()) {
                stopMusic(); // Parar a música do menu
                game.setState(new GameState(new Arena(20, 20, 60, 0))); // Iniciar o jogo
            } else if (getModel().isSelectedGuide()) {
                stopMusic(); // Parar a música do menu
                game.setState(new GuideState());
            } else if (getModel().isSelectedExit()) {
                stopMusic(); // Parar a música do menu
                game.setState(null); // Sair do jogo
            }
        }
    }

    public void stopMusic() {
        if (musicPlayer != null) {
            musicPlayer.stopMusic();
        }
    }
}
