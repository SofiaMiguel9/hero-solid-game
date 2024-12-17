package com.SofiaMiguel9.projeto.state;

import com.SofiaMiguel9.projeto.Game;
import com.SofiaMiguel9.projeto.viewer.Viewer;
import com.SofiaMiguel9.projeto.viewer.menu.MenuViewer;

public class GameOverState extends State<Integer> {
    private final int score;

    public GameOverState(int score) {
        super(score); // Passa o score como modelo
        this.score = score;
    }

    @Override
    protected Viewer<Integer> getViewer() {
        // Cria o MenuViewer de forma simplificada (se não aceita parâmetros)
        return new MenuViewer(); // Use o construtor padrão do MenuViewer
    }

    @Override
    public void step(Game game, long time) {
        // Se o jogador pressionar ENTER, volta para o MenuState
        if (game.getNextAction() == Game.ACTION.SELECT) {
            game.setState(new MenuState());
        }
    }
}
