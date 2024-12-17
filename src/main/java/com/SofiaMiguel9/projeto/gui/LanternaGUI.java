package com.SofiaMiguel9.projeto.gui;

import com.SofiaMiguel9.projeto.model.Position;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers.SpikeBarrier;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.Barriers.WallBarrier;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.ClockPowerup;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.StarPowerup;
import com.SofiaMiguel9.projeto.model.game.elements.Factory.PowerUps.ShieldPowerup;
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
    private final TextGraphics textGraphics;

    public LanternaGUI(int width, int height) throws IOException, FontFormatException, URISyntaxException {

        // Carrega a fonte NotoSansMono e aplica ao terminal
        AWTTerminalFontConfiguration fontConfig = loadFont("fonts/NotoSansMono.ttf", 25);

        Terminal terminal = createTerminal(width, height, fontConfig);
        this.screen = createScreen(terminal);
        this.textGraphics = screen.newTextGraphics();
    }

    private Screen createScreen(Terminal terminal) throws IOException {
        Screen screen = new TerminalScreen(terminal);
        screen.setCursorPosition(null);
        screen.startScreen();
        screen.doResizeIfNecessary();
        return screen;
    }

    private Terminal createTerminal(int width, int height, AWTTerminalFontConfiguration fontConfig) throws IOException {
        TerminalSize terminalSize = new TerminalSize(width, height + 1);
        DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory()
                .setInitialTerminalSize(terminalSize)
                .setTerminalEmulatorFontConfiguration(fontConfig)
                .setForceAWTOverSwing(true); // Força o uso de AWT para o terminal
        return terminalFactory.createTerminal();
    }


    private AWTTerminalFontConfiguration loadFont(String fontPath, float size) throws FontFormatException, IOException {
        URL resource = getClass().getClassLoader().getResource(fontPath);

        if (resource == null) {
            throw new IOException("Font file not found in classpath: fonts/FiraMono-Regular.ttf");
        }

        // Create the font from the InputStream
        try (InputStream fontStream = resource.openStream()) {

            Font font = Font.createFont(Font.TRUETYPE_FONT, fontStream).deriveFont(size);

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

        // Nova tecla 'M' para ativar o MissilePowerup
        if (keyStroke.getKeyType() == KeyType.Character && keyStroke.getCharacter() == 'm') {
            return ACTION.USE_POWERUP;
        }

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
        drawText(position, "H", "#FFFF00");
    }

    @Override
    public void drawWall(Position position) {
        drawCharacter(position.getX(), position.getY(), '#', "#FFFFFF");
    }



    @Override
    public void drawWallBarrier(WallBarrier wallBarrier) {

        for (int i = 0; i < wallBarrier.getWidth(); i++) {
            drawText(new Position(wallBarrier.getPosition().getX() + i, wallBarrier.getPosition().getY()), "-", "#FFFFFF");

        }
    }

    @Override
    public void drawSpikeBarrier(SpikeBarrier spikeBarrier) {

        for (int i = 0; i < spikeBarrier.getWidth(); i++) {
            drawText(new Position(spikeBarrier.getPosition().getX() + i, spikeBarrier.getPosition().getY()), "*", "#898989");
        }
    }

    @Override
    public void drawClockPowerUp(ClockPowerup clockPowerup) {

    }

    @Override
    public void drawShieldPowerUp(ShieldPowerup shieldPowerup) {

    }

    @Override
    public void drawStarPowerUp(StarPowerup starPowerup) {
        drawCharacter(starPowerup.getPosition().getX(), starPowerup.getPosition().getY(), 'S', "#898989");
    }

}
