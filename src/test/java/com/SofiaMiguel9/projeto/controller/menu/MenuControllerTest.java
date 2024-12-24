package com.SofiaMiguel9.projeto.controller.menu;


import com.SofiaMiguel9.projeto.Game;
import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.model.menu.Menu;
import com.SofiaMiguel9.projeto.state.MenuState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

public class MenuControllerTest {

    private MenuController controller;
    private Game game;
    private Menu menuModel;

    @BeforeEach
    public void setUp() {
        menuModel = mock(Menu.class);
        game = mock(Game.class);
        controller = new MenuController(menuModel);
    }

    @Test
    public void testStepWithUpAction() throws IOException {
        // Simulate the UP action
        controller.step(game, GUI.ACTION.UP, 0L);

        // Verify that the previous entry method is called on the Menu model
        verify(menuModel).previousEntry();
    }
}
