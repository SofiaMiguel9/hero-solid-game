package com.SofiaMiguel9.projeto.gui;

import com.SofiaMiguel9.projeto.model.Position;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers.InvertControllerBarrier;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers.SpikeBarrier;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers.WallBarrier;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.ClockPowerup;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.MissilePowerup;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.SlowmoPowerup;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.StarPowerup;
import com.SofiaMiguel9.projeto.viewer.game.FallingElementViewer.PowerUpsViewer.ClockPowerupViewer;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.swing.AWTTerminalFontConfiguration;

import java.awt.*;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.net.URL;

public class LanternaGUI implements GUI {
    private final Screen screen;

    public LanternaGUI(Screen screen) {
        this.screen = screen;
    }

    public LanternaGUI(int width, int height) throws IOException, FontFormatException, URISyntaxException {
        AWTTerminalFontConfiguration fontConfig = loadFiraMonoFont();
        Terminal terminal = createTerminal(width, height, fontConfig);
        this.screen = createScreen(terminal);
    }

    private Screen createScreen(Terminal terminal) throws IOException {
        final Screen screen;
        screen = new TerminalScreen(terminal);

        screen.setCursorPosition(null);
        screen.startScreen();
        screen.doResizeIfNecessary();
        return screen;
    }

    private Terminal createTerminal(int width, int height, AWTTerminalFontConfiguration fontConfig) throws IOException {
        TerminalSize terminalSize = new TerminalSize(width, height + 1);
        DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory()
                .setInitialTerminalSize(terminalSize);
        terminalFactory.setForceAWTOverSwing(true);
        terminalFactory.setTerminalEmulatorFontConfiguration(fontConfig);
        Terminal terminal = terminalFactory.createTerminal();
        return terminal;
    }

    private AWTTerminalFontConfiguration loadFiraMonoFont() throws FontFormatException, IOException {
        // Load the font from the classpath
        URL resource = getClass().getClassLoader().getResource("fonts/FiraMono-Regular.ttf");

        // Check if the resource was found
        if (resource == null) {
            throw new IOException("Font file not found in classpath: fonts/FiraMono-Regular.ttf");
        }

        // Create the font from the InputStream
        try (InputStream fontStream = resource.openStream()) {
            Font font = Font.createFont(Font.TRUETYPE_FONT, fontStream);

            // Register the font with the graphics environment
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(font);

            // Derive the font with the desired style and size
            Font loadedFont = font.deriveFont(Font.PLAIN, 25);
            AWTTerminalFontConfiguration fontConfig = AWTTerminalFontConfiguration.newInstance(loadedFont);
            return fontConfig;
        }
    }

    @Override
    public ACTION getNextAction() throws IOException {
        KeyStroke keyStroke = screen.pollInput();
        if (keyStroke == null) return ACTION.NONE;

        if (keyStroke.getKeyType() == KeyType.EOF) return ACTION.QUIT;
        if (keyStroke.getKeyType() == KeyType.Character && keyStroke.getCharacter() == 'q') return ACTION.QUIT;

        if (keyStroke.getKeyType() == KeyType.ArrowUp) return ACTION.UP;
        if (keyStroke.getKeyType() == KeyType.ArrowRight) return ACTION.RIGHT;
        if (keyStroke.getKeyType() == KeyType.ArrowDown) return ACTION.DOWN;
        if (keyStroke.getKeyType() == KeyType.ArrowLeft) return ACTION.LEFT;

        if (keyStroke.getKeyType() == KeyType.Enter) return ACTION.SELECT;

        return ACTION.NONE;
    }

    @Override
    public void refresh() throws IOException {
        screen.refresh();
    }

    @Override
    public void close() throws IOException {
        screen.close();
    }

    @Override
    public void clear() {
        screen.clear();
    }


    @Override
    public void drawText(Position position, String text, String color) {
        TextGraphics tg = screen.newTextGraphics();
        tg.setForegroundColor(TextColor.Factory.fromString(color));
        tg.putString(position.getX(), position.getY(), text);
    }


    public void drawCharacter(int x, int y, char c, String color) {
        TextGraphics tg = screen.newTextGraphics();
        tg.setForegroundColor(TextColor.Factory.fromString(color));
        tg.putString(x,y,""+ c);
    }

    @Override
    public void drawPlayer(Position position) {
        drawCharacter(position.getX(), position.getY(), 'H', "#00FF00");
    }

    @Override
    public void drawWall(Position position) {
        drawCharacter(position.getX(), position.getY(), '#', "#FFFFFF");
    }

    @Override
    public void drawWallBarrier(WallBarrier wallBarrier) {
        // Get the width of the barrier from the WallBarrier object
        int width = wallBarrier.getWidth();

        // Draw the barrier horizontally, covering the specified width
        for (int i = 0; i < width; i++) {
            drawCharacter(wallBarrier.getPosition().getX() + i, wallBarrier.getPosition().getY(), '-', "#FFFFFF");
        }
    }

    @Override
    public void drawSpikeBarrier(SpikeBarrier spikeBarrier) {
        // Get the width of the barrier from the WallBarrier object
        int width = spikeBarrier.getWidth();

        // Draw the barrier horizontally, covering the specified width
        for (int i = 0; i < width; i++) {
            drawCharacter(spikeBarrier.getPosition().getX() + i, spikeBarrier.getPosition().getY(), '*', "#898989");
        }
    }

    @Override
    public void drawInvertControllerBarrier(InvertControllerBarrier invertControllerBarrier){
        int width = invertControllerBarrier.getWidth();

        for (int i = 0; i < width; i++){
            drawCharacter(invertControllerBarrier.getPosition().getX() + i, invertControllerBarrier.getPosition().getY(), '@', "#CC8899");
        }
    }

    @Override
    public void drawClockPowerUp(ClockPowerup clockPowerup) {
        drawCharacter(clockPowerup.getPosition().getX(), clockPowerup.getPosition().getY(), 'C', "#00FFFF");
    }

    @Override
    public void drawMissilePowerUp(MissilePowerup missilePowerup) {
        drawCharacter(missilePowerup.getPosition().getX(), missilePowerup.getPosition().getY(), 'M', "#FF0000");
    }

    @Override
    public void drawStarPowerUp(StarPowerup starPowerup) {
        drawCharacter(starPowerup.getPosition().getX(), starPowerup.getPosition().getY(), 'S', "#FFFF00");
    }

    @Override
    public void drawSlowmoPowerUp(SlowmoPowerup slowmoPowerup) {
        drawCharacter(slowmoPowerup.getPosition().getX(), slowmoPowerup.getPosition().getY(), 'T', "#FFA500");
    }


}