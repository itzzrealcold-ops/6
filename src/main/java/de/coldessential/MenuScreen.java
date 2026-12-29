package de.coldessential;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;

public class MenuScreen extends Screen {
    private static final String[] NAMES = {"Drop Protection", "Größen", "Effekte", "Inventar", "Designs", "Mod an/aus"};
    private final ItemStack[] icons = {new ItemStack(Items.SHIELD), new ItemStack(Items.DIAMOND_SWORD),
            new ItemStack(Items.TOTEM_OF_UNDYING), new ItemStack(Items.CHEST), new ItemStack(Items.PAINTING),
            new ItemStack(Items.LEVER)};

    public MenuScreen() {
        super(Text.literal("Cold Essential"));
    }

    private int x(int i) { return width / 2 - 117 + (i % 3) * 80; }
    private int y(int i) { return height / 2 - 100 + 40 + (i / 3) * 70; }

    @Override
    protected void init() {
        addDrawableChild(ButtonWidget.builder(Text.literal("§6Packs"), b -> client.setScreen(new PackScreen()))
                .dimensions(width / 2 - 117, height / 2 + 82, 115, 18).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("§6Sounds"), b -> client.setScreen(new SoundScreen()))
                .dimensions(width / 2 + 2, height / 2 + 82, 115, 18).build());
        for (int i = 0; i < 6; i++) {
            int n = i;
            addSelectableChild(ButtonWidget.builder(Text.literal(NAMES[i]), b -> {
                if (n == 0) client.setScreen(new DropScreen());
                else if (n == 1) client.setScreen(new SizeScreen());
                else if (n == 2) client.setScreen(new ExtraScreen(1));
                else if (n == 3) client.setScreen(new InvScreen());
                else if (n == 4) client.setScreen(new DesignScreen());
                else {
                    Config.data.enabled = !Config.data.enabled;
                    Config.save();
                }
            }).dimensions(x(i), y(i), 74, 60).build());
        }
    }

    @Override
    public void renderBackground(DrawContext c, int mouseX, int mouseY, float delta) {
        Backgrounds.window(c, width, height, Config.data.theme);
    }

    @Override
    public void render(DrawContext c, int mouseX, int mouseY, float delta) {
        super.render(c, mouseX, mouseY, delta);
        DropScreen.title(c, width / 2 - 83, height / 2 - 90);
        for (int i = 0; i < 6; i++) {
            boolean hover = mouseX >= x(i) && mouseX < x(i) + 74 && mouseY >= y(i) && mouseY < y(i) + 60;
            DropScreen.box(c, x(i), y(i), 74, 60, hover ? 0xFFFFD021 : 0xFF3A4668);
            DropScreen.box(c, x(i) + 1, y(i) + 1, 72, 58, 0xA01D2540);
            c.drawItem(icons[i], x(i) + 29, y(i) + 12);
            String label = i == 5 ? (Config.data.enabled ? "§aMod: AN" : "§cMod: AUS") : NAMES[i];
            c.drawCenteredTextWithShadow(textRenderer, label, x(i) + 37, y(i) + 42, 0xFFFFFFFF);
        }
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
