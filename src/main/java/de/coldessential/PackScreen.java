package de.coldessential;

import java.util.*;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class PackScreen extends ListScreen {
    private static final String[] CATS = {"crystal", "obsidian", "pearl", "apple", "anchor", "glowstone",
            "mace", "totem", "fire", "sky", "hotbar", "font"};
    private static final String[] NAMES = {"End Crystal", "Obsidian", "Perle", "Gapple", "Anchor", "Glowstone",
            "Mace", "Totem", "Feuer", "Himmel", "Hotbar", "Schrift"};
    private int category;
    public PackScreen() { super("Packs"); }

    protected void header(int l, int t) {
        button("Kategorie: " + NAMES[category] + "  ▶", l + 60, t + 18, 180, () -> {
            category = (category + 1) % CATS.length;
            scroll = 0;
            clearAndInit();
        });
    }

    protected List<Row> rows() {
        var manager = client.getResourcePackManager();
        manager.scanPacks();
        String prefix = "file/cold-" + CATS[category] + "__";
        var ids = manager.getIds().stream().filter(id -> id.startsWith(prefix)).sorted().toList();
        List<Row> out = new ArrayList<>();
        for (String id : ids) {
            boolean on = manager.getEnabledIds().contains(id);
            out.add(new Row((on ? "§a✔ " : "") + id.substring(prefix.length()).replace(".zip", ""), new ItemStack(Items.PAPER), () -> {
                for (String other : ids) manager.disable(other);
                if (!on) manager.enable(id);
                client.options.refreshResourcePacks(manager);
            }));
        }
        return out;
    }
}
