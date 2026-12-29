package de.coldessential;

import java.util.function.Supplier;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ExtraScreen extends Screen {
    private final int page;

    public ExtraScreen(int page) {
        super(Text.literal("Cold Essential"));
        this.page = page;
    }

    @Override
    protected void init() {
        if (page == 0) {
            row(50, () -> "Item-Größe in der Hand: " + Config.data.handScale + "x", () -> Config.data.handScale = next(Config.data.handScale));
            row(76, () -> "Größe gedroppter Items: " + Config.data.dropScale + "x", () -> Config.data.dropScale = next(Config.data.dropScale));
        } else if (page == 1) {
            row(50, () -> "Effekte: " + (Config.data.effects ? "AN" : "AUS"), () -> Config.data.effects = !Config.data.effects);
        } else if (page == 2) {
            row(50, () -> "Inventar speichern", () -> {
                for (int i = 0; i < 36; i++) {
                    ItemStack s = client.player.getInventory().getStack(i);
                    Config.data.saved[i] = s.isEmpty() ? null : Config.id(s);
                }
            });
        } else {
            for (int i = 0; i < Backgrounds.NAMES.length; i++) {
                int n = i;
                row(36 + i * 24, () -> (Config.data.theme == n ? "§6✔ " : "") + Backgrounds.NAMES[n], () -> {
                    Config.data.theme = n;
                    client.setScreen(new ExtraScreen(3));
                });
            }
        }
        row(174, () -> "Zurück", () -> client.setScreen(new MenuScreen()));
    }

    private static float next(float v) {
        return v >= 2f ? 0.5f : v + 0.25f;
    }

    private void row(int y, Supplier<String> label, Runnable action) {
        addDrawableChild(ButtonWidget.builder(Text.literal(label.get()), b -> {
            action.run();
            Config.save();
            b.setMessage(Text.literal(label.get()));
        }).dimensions(width / 2 - 100, height / 2 - 100 + y, 200, 20).build());
    }

    @Override
    public void renderBackground(DrawContext c, int mouseX, int mouseY, float delta) {
        Backgrounds.window(c, width, height, Config.data.theme);
    }

    @Override
    public void render(DrawContext c, int mouseX, int mouseY, float delta) {
        super.render(c, mouseX, mouseY, delta);
        DropScreen.title(c, width / 2 - 83, height / 2 - 90);
        if (page != 2) return;
        c.drawCenteredTextWithShadow(textRenderer, "Gespeichertes Inventar:", width / 2, height / 2 - 10, 0xFFFFD021);
        for (int i = 0; i < 36; i++) {
            if (Config.data.saved[i] == null) continue;
            int row = i < 9 ? 3 : i / 9 - 1;
            c.drawItem(new ItemStack(Registries.ITEM.get(Identifier.of(Config.data.saved[i]))), width / 2 - 81 + (i % 9) * 18, height / 2 + 2 + row * 18);
        }
    }
}
