package com.SofiaMiguel9.projeto.controller.GameOver;

import static org.mockito.Mockito.*;


import com.SofiaMiguel9.projeto.controller.GameOver.GameOverController;

import com.SofiaMiguel9.projeto.Game;
import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.model.GameOver.GameOver;
import com.SofiaMiguel9.projeto.model.menu.Menu;
import com.SofiaMiguel9.projeto.state.MenuState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GameOverControllerTest {

    private GameOverController controller;
    private Game game;
    private GameOver gameOverModel;

    @BeforeEach
    public void setUp() {
        gameOverModel = mock(GameOver.class);
        game = mock(Game.class);
        controller = new GameOverController(gameOverModel);
    }

    @Test
    public void testStepWithSelectAction() {
        // Simulate the SELECT action
        controller.step(game, GUI.ACTION.SELECT, 0L);

        // Verify that the game state is changed to a new MenuState
        verify(game).setState(any(MenuState.class));
    }

}
