package com.SofiaMiguel9.projeto.State;

import com.SofiaMiguel9.projeto.Application;
import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.state.MainMenu;

public class GuideState {
    @Override
    public void step(Application game, GUI.ACTION action) {
        if (action == GUI.ACTION.SELECT) {
            game.setState(new MainMenu());
        }
    }

    @Override
    public void render() {
        System.out.println("=== GAME GUIDE ===");
        System.out.println("1. Use the arrow keys to move.");
        System.out.println("2. Avoid obstacles.");
        System.out.println("3. Collect powerups to score points.");
        System.out.println("Press SELECT to return to the main menu.");
    }
}
