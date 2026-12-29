package de.coldessential;

import java.util.List;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

/** Scrollbare Liste im Menüfenster */
public abstract class ListScreen extends Screen {
    protected record Row(String label, ItemStack icon, Runnable action) {}
    private static final int VISIBLE = 6;
    private List<Row> rows = List.of();
    protected int scroll;

    protected ListScreen(String title) { super(Text.literal(title)); }

    protected abstract List<Row> rows();
    protected void header(int left, int top) {}

    protected void button(String label, int x, int y, int w, Runnable action) {
        addDrawableChild(ButtonWidget.builder(Text.literal(label), b -> action.run()).dimensions(x, y, w, 18).build());
    }

    @Override
    protected void init() {
        int l = width / 2 - 150, t = height / 2 - 104;
        header(l, t);
        rows = rows();
        scroll = Math.max(0, Math.min(scroll, rows.size() - VISIBLE));
        for (int i = 0; i < VISIBLE && scroll + i < rows.size(); i++) {
            Row row = rows.get(scroll + i);
            button(row.label(), l + 24, t + 52 + i * 21, 276, () -> {
                row.action().run();
                Config.save();
                clearAndInit();
            });
        }
        button("◀ Zurück", l, t + 188, 80, () -> client.setScreen(new MenuScreen()));
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontal, double vertical) {
        scroll -= (int) Math.signum(vertical);
        clearAndInit();
        return true;
    }

    @Override
    public void renderBackground(DrawContext c, int mouseX, int mouseY, float delta) {
        Backgrounds.window(c, width, height, Config.data.theme);
    }

    @Override
    public void render(DrawContext c, int mouseX, int mouseY, float delta) {
        super.render(c, mouseX, mouseY, delta);
        int l = width / 2 - 150, t = height / 2 - 104;
        c.drawCenteredTextWithShadow(textRenderer, "§6§l" + title.getString(), width / 2, t, 0xFFFFFFFF);
        for (int i = 0; i < VISIBLE && scroll + i < rows.size(); i++)
            c.drawItem(rows.get(scroll + i).icon(), l + 3, t + 53 + i * 21);
        if (rows.size() > VISIBLE)
            c.drawTextWithShadow(textRenderer, "Scrollen: " + (scroll + 1) + "/" + (rows.size() - VISIBLE + 1), l + 210, t + 192, 0xFF9FB4D8);
    }

    @Override
    public boolean shouldPause() { return false; }
}
