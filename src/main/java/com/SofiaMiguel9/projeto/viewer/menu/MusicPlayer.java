package com.SofiaMiguel9.projeto.viewer.menu;

import javax.sound.sampled.*;
import java.io.InputStream;

public class MusicPlayer {
    private static MusicPlayer instance = null;
    private Clip clip;

    private MusicPlayer() {}

    public static MusicPlayer getInstance() {
        if (instance == null) {
            instance = new MusicPlayer();
        }
        return instance;
    }

    public void playMusic(String path, boolean loop) {
        stopMusic(); // Garante que qualquer música anterior pare
        try {
            // Carrega o arquivo de música do diretório resources
            InputStream audioSrc = getClass().getClassLoader().getResourceAsStream("audio/" + path);
            if (audioSrc == null) {
                System.err.println("Erro: Arquivo de música não encontrado: " + path);
                return;
            }

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioSrc);
            clip = AudioSystem.getClip();
            clip.open(audioStream);

            if (loop) {
                clip.loop(Clip.LOOP_CONTINUOUSLY);
            } else {
                clip.start();
            }
            System.out.println("Música iniciada: " + path);

        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Erro ao carregar música: " + e.getMessage());
        }
    }

    public void stopMusic() {
        if (clip != null && clip.isRunning()) {
            clip.stop();
            clip.close();
            System.out.println("Música parada.");
        }
    }
}
