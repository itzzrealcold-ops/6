package de.coldessential;

import java.util.*;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class DesignScreen extends ListScreen {
    public DesignScreen() { super("Designs"); }

    protected List<Row> rows() {
        List<Row> out = new ArrayList<>();
        for (int i = 0; i < Backgrounds.NAMES.length; i++) {
            int n = i;
            out.add(new Row((Config.data.theme == n ? "§a✔ " : "") + Backgrounds.NAMES[n], new ItemStack(Items.PAINTING),
                    () -> Config.data.theme = n));
        }
        return out;
    }
}
