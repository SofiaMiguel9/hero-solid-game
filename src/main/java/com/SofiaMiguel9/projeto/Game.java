package com.SofiaMiguel9.projeto;

import com.SofiaMiguel9.projeto.gui.LanternaGUI;
import com.SofiaMiguel9.projeto.model.menu.Menu;
import com.SofiaMiguel9.projeto.state.MenuState;
import com.SofiaMiguel9.projeto.state.State;
import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;

public class Game {
    private final LanternaGUI gui; // GUI para renderização
    private State<?> state; // Estado atual do jogo

    public Game() throws FontFormatException, IOException, URISyntaxException {
        this.gui = new LanternaGUI(55, 20); // Inicializa o GUI
        this.state = new MenuState(new Menu()); // Define o estado inicial como MenuState
    }

    public static void main(String[] args) throws FontFormatException, IOException, URISyntaxException {
        new Game().start(); // Inicia o jogo
    }

    public void setState(State<?> state) {
        this.state = state; // Muda o estado atual
    }

    private void start() throws IOException {
        long lastTime = System.currentTimeMillis();     // Tempo inicial

        // Loop principal do jogo
        while (this.state != null) {
            long currentTime = System.currentTimeMillis();
            long deltaTime = currentTime - lastTime; // Calcula o tempo entre frames
            lastTime = currentTime;

            // Chama o método step do estado atual
            state.step(this, gui, deltaTime);
            // Atualiza a interface gráfica
            gui.refresh();

            // Pequena pausa para controlar a taxa de frames
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt(); // Restaura o status interrompido
            }
        }
        gui.close(); // Fecha a GUI quando o jogo termina
    }
}
