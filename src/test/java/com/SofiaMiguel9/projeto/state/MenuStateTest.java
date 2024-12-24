package com.SofiaMiguel9.projeto.state;

import com.SofiaMiguel9.projeto.controller.menu.MenuController;
import com.SofiaMiguel9.projeto.model.menu.Menu;
import com.SofiaMiguel9.projeto.state.MenuState;
import com.SofiaMiguel9.projeto.viewer.menu.MenuViewer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;

public class MenuStateTest {

    @Test
    public void testGetViewer() {
        Menu menu = mock(Menu.class);
        MenuState menuState = new MenuState(menu);

        MenuViewer viewer = menuState.getViewer();

        assertNotNull(viewer);
        assertEquals(MenuViewer.class, viewer.getClass());
    }

    @Test
    public void testGetController() {
        Menu menu = mock(Menu.class);
        MenuState menuState = new MenuState(menu);

        MenuController controller = menuState.getController();

        assertNotNull(controller);
        assertEquals(MenuController.class, controller.getClass());
    }
}
