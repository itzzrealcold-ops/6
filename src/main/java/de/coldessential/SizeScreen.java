package de.coldessential;

import java.util.*;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class SizeScreen extends ListScreen {
    private boolean dropped;
    public SizeScreen() { super("Größen pro Item"); }

    protected void header(int l, int t) {
        button(dropped ? "Auf dem Boden (wechseln)" : "In der Hand (wechseln)", l + 60, t + 18, 180, () -> {
            dropped = !dropped;
            clearAndInit();
        });
    }

    protected List<Row> rows() {
        Map<String, Float> sizes = dropped ? Config.data.dropSizes : Config.data.handSizes;
        Map<String, ItemStack> found = new LinkedHashMap<>();
        for (int i = 0; i < client.player.getInventory().size(); i++) {
            ItemStack s = client.player.getInventory().getStack(i);
            if (!s.isEmpty()) found.putIfAbsent(Config.id(s), s);
        }
        List<Row> out = new ArrayList<>();
        found.forEach((id, s) -> {
            float v = sizes.getOrDefault(id, 1f);
            out.add(new Row(s.getName().getString() + ": " + v + "x", s, () -> sizes.put(id, v >= 2f ? 0.5f : v + 0.25f)));
        });
        return out;
    }
}
