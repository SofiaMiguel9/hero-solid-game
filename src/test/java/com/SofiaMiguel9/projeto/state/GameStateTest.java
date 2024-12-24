package com.SofiaMiguel9.projeto.state;

import com.SofiaMiguel9.projeto.controller.Controller;
import com.SofiaMiguel9.projeto.controller.game.ArenaController;
import com.SofiaMiguel9.projeto.model.game.arena.Arena;
import com.SofiaMiguel9.projeto.state.GameState;
import com.SofiaMiguel9.projeto.viewer.Viewer;
import com.SofiaMiguel9.projeto.viewer.game.GameViewer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;

public class GameStateTest {

    @Test
    public void testGetViewer() {
        Arena arena = mock(Arena.class);
        GameState gameState = new GameState(arena);

        Viewer<Arena> viewer = gameState.getViewer();

        assertNotNull(viewer);
        assertEquals(GameViewer.class, viewer.getClass());
    }

    @Test
    public void testGetController() {
        Arena arena = mock(Arena.class);
        GameState gameState = new GameState(arena);

        Controller<Arena> controller = gameState.getController();

        assertNotNull(controller);
        assertEquals(ArenaController.class, controller.getClass());
    }
}
