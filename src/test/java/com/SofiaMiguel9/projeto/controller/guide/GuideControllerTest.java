package com.SofiaMiguel9.projeto.controller.guide;

import com.SofiaMiguel9.projeto.Game;
import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.state.MenuState;
import com.SofiaMiguel9.projeto.model.guide.Guide;
import com.SofiaMiguel9.projeto.model.menu.Menu;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

public class GuideControllerTest {

    private GuideController controller;
    private Game game;

    private Guide guideModel;

    @BeforeEach
    public void setUp() {
        guideModel = mock(Guide.class);
        game = mock(Game.class);
        controller = new GuideController(guideModel);
    }

    @Test
    public void testStepWithSelectAction() {
        // Simulate the SELECT action
        controller.step(game, GUI.ACTION.SELECT, 0L);

        // Verify that the game's state is changed to a new MenuState
        verify(game).setState(any(MenuState.class));
    }
}
