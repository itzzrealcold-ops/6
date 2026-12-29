package de.coldessential;

import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class PauseButton {
    // Eigenes Logo: Schneeflocke, 11x11
    private static final String[] LOGO = {
        ".....#.....", ".#..###..#.", "..#..#..#..", "...#.#.#...", ".#..###..#.",
        "###########", ".#..###..#.", "...#.#.#...", "..#..#..#..", ".#..###..#.", ".....#....."};

    public static void register() {
        ScreenEvents.AFTER_INIT.register((client, screen, w, h) -> {
            if (!(screen instanceof GameMenuScreen)) return;
            int x = w / 2 - 126, y = h / 4 + 32;
            Screens.getButtons(screen).add(ButtonWidget.builder(Text.empty(), b -> client.setScreen(new MenuScreen()))
                    .dimensions(x, y, 20, 20).build());
            ScreenEvents.afterRender(screen).register((s, c, mouseX, mouseY, delta) -> {
                for (int row = 0; row < 11; row++) for (int col = 0; col < 11; col++)
                    if (LOGO[row].charAt(col) == '#')
                        c.fill(x + 4 + col, y + 4 + row, x + 5 + col, y + 5 + row, row < 5 ? 0xFFFFFFFF : 0xFF7FD4FF);
            });
        });
    }
}
