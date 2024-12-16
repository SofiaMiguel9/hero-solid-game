package com.SofiaMiguel9.projeto.viewer.game.ElementViewer;

import com.SofiaMiguel9.projeto.gui.GUI;
import com.SofiaMiguel9.projeto.model.game.elements.Player;

public class PlayerViewer implements ElementViewer<Player> {


    @Override
    public void draw(Player player, GUI gui) {
        gui.drawPlayer(player.getPosition());

    }
}
