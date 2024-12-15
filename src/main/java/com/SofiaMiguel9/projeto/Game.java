package com.SofiaMiguel9.projeto;

import com.SofiaMiguel9.projeto.gui.LanternaGUI;
import com.SofiaMiguel9.projeto.model.menu.Menu;
import com.SofiaMiguel9.projeto.state.MenuState;
import com.SofiaMiguel9.projeto.state.State;

import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;

public class Game {
    private final LanternaGUI gui; // GUI for rendering
    private State<?> state; // Current state of the game

    public Game() throws FontFormatException, IOException, URISyntaxException {
        this.gui = new LanternaGUI(55, 15); // Initialize the GUI
        this.state = new MenuState(new Menu()); // Set the initial state to MenuState
    }

    public static void main(String[] args) throws FontFormatException, IOException, URISyntaxException{
        new Game().start(); // Start the game

    }

    public void setState(State<?> state) {
        this.state = state; // Change the current state
    }

    private void start() throws IOException {

        // Main game loop
        while (this.state != null) {
            long lastTime = System.currentTimeMillis();
            long currentTime = System.currentTimeMillis();
            long deltaTime = currentTime - lastTime; // Calculate time since last frame
            lastTime = currentTime;

            // Call the step method of the current state
            state.step(this, gui, deltaTime);

            // Refresh the GUI to show the latest changes
            gui.refresh();

            // Sleep for a short duration to control the frame rate
            try {
                Thread.sleep(100); // Sleep for 100 milliseconds (10 FPS)
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt(); // Restore interrupted status
            }
        }
        gui.close(); // Close the GUI when the game ends
    }
}