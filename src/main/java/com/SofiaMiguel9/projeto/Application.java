import com.SofiaMiguel9.projeto.MenuState;
import com.SofiaMiguel9.projeto.State;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.screen.Screen;

import java.io.IOException;

public class Application {
    private Screen screen;
    private State currentState;

    public static void main(String[] args) {
        Application app = new Application();
        app.start();
    }

    public Application() {
        try {
            Terminal terminal = new DefaultTerminalFactory().createTerminal();
            screen = new TerminalScreen(terminal);
            screen.startScreen();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void start() {
        currentState = new MenuState(screen); // Start with the main menu
        gameLoop();
    }

    public void gameLoop() {
        while (true) {
            currentState.handleInput();
            currentState.update();
            currentState.render();

            try {
                Thread.sleep(100); // Sleep for a bit to simulate game loop timing
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void changeState(State newState) {
        currentState = newState;
    }
}
