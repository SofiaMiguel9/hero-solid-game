package com.SofiaMiguel9.projeto.state;

import com.SofiaMiguel9.projeto.Game;
import com.SofiaMiguel9.projeto.controller.Controller;
import com.SofiaMiguel9.projeto.controller.guide.GuideController;
import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.model.guide.Guide;
import com.SofiaMiguel9.projeto.model.menu.Menu;
import com.SofiaMiguel9.projeto.viewer.Viewer;
import com.SofiaMiguel9.projeto.viewer.guide.GuideViewer;

public class GuideState extends State<Guide> {
    public GuideState(Guide guide) {super(guide);}

    @Override
    protected Viewer<Guide> getViewer() {
        return new GuideViewer(getModel());
    }

    @Override
    protected Controller<Guide> getController() {
        return new GuideController(getModel());
    }
}
