package com.SofiaMiguel9.projeto.state;

import com.SofiaMiguel9.projeto.controller.Controller;
import com.SofiaMiguel9.projeto.controller.guide.GuideController;
import com.SofiaMiguel9.projeto.model.guide.Guide;
import com.SofiaMiguel9.projeto.viewer.Viewer;
import com.SofiaMiguel9.projeto.viewer.guide.GuideViewer;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;

public class GuideStateTest {

    @Test
    public void testGetViewer() {
        Guide guide = mock(Guide.class);
        GuideState guideState = new GuideState(guide);

        Viewer<Guide> viewer = guideState.getViewer();

        assertNotNull(viewer);
        assertEquals(GuideViewer.class, viewer.getClass());
    }

    @Test
    public void testGetController() {
        Guide guide = mock(Guide.class);
        GuideState guideState = new GuideState(guide);

        Controller<Guide> controller = guideState.getController();

        assertNotNull(controller);
        assertEquals(GuideController.class, controller.getClass());
    }
}
