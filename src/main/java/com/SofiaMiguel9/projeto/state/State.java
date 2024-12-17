package com.SofiaMiguel9.projeto.state;

import com.SofiaMiguel9.projeto.Game;
import com.SofiaMiguel9.projeto.controller.Controller;
import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.viewer.Viewer;
import com.SofiaMiguel9.projeto.viewer.menu.MusicPlayer;

import java.io.IOException;

public abstract class State<T> {
    private final T model;
    private final Controller<T> controller;
    private final Viewer<T> viewer;
    protected static final MusicPlayer musicPlayer = MusicPlayer.getInstance(); // Instância única do MusicPlayer

    // Construtor
    public State(T model) {
        this.model = model;
        this.viewer = getViewer();
        this.controller = getController();
    }

    // Método step principal - chamado no loop do jogo
    public void step(Game game, GUI gui, long deltaTime) throws IOException {
        // Obtém a ação do usuário
        GUI.ACTION action = gui.getNextAction();

        // Processa o input no Controller
        controller.step(game, action, deltaTime);

        // Atualiza a interface visual usando o Viewer
        viewer.draw(gui);
    }

    // Métodos abstratos que as subclasses devem implementar
    protected abstract Viewer<T> getViewer();
    protected abstract Controller<T> getController();

    // Getter para o modelo associado ao estado
    public T getModel() {
        return model;
    }

    // Método para parar a música
    public void stopMusic() {
        musicPlayer.stopMusic();
    }
}
