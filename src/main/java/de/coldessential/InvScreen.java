package de.coldessential;

import java.util.*;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class InvScreen extends ListScreen {
    private String name = "";
    private Config.Inv open;
    public InvScreen() { super("Inventare"); }

    protected void header(int l, int t) {
        var field = new net.minecraft.client.gui.widget.TextFieldWidget(textRenderer, l + 24, t + 18, 180, 18, net.minecraft.text.Text.literal("Name"));
        field.setText(name);
        field.setPlaceholder(net.minecraft.text.Text.literal("Name eingeben"));
        field.setChangedListener(v -> name = v);
        addDrawableChild(field);
        button("Speichern", l + 210, t + 18, 90, () -> {
            Config.Inv inv = new Config.Inv();
            inv.name = name.isBlank() ? "Inventar " + (Config.data.inventories.size() + 1) : name;
            for (int i = 0; i < 36; i++) {
                ItemStack s = client.player.getInventory().getStack(i);
                inv.items[i] = s.isEmpty() ? null : Config.id(s);
            }
            Config.data.inventories.add(inv);
            Config.save();
            name = "";
            clearAndInit();
        });
        if (open != null) button("Löschen", l + 90, t + 188, 80, () -> {
            Config.data.inventories.remove(open);
            open = null;
            Config.save();
            clearAndInit();
        });
    }

    protected List<Row> rows() {
        List<Row> out = new ArrayList<>();
        if (open == null) {
            for (Config.Inv inv : Config.data.inventories)
                out.add(new Row(inv.name, new ItemStack(Items.CHEST), () -> open = inv));
        } else {
            out.add(new Row("§e" + open.name + " (zur Liste)", new ItemStack(Items.CHEST), () -> open = null));
            for (int i = 0; i < 36; i++) {
                if (open.items[i] == null) continue;
                ItemStack s = new ItemStack(Registries.ITEM.get(Identifier.of(open.items[i])));
                out.add(new Row((i < 9 ? "Hotbar " + (i + 1) : "Inventar") + ": " + s.getName().getString(), s, () -> {}));
            }
        }
        return out;
    }
}
