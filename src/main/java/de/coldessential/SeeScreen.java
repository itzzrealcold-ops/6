package de.coldessential;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

public class SeeScreen extends Screen {
    private final PlayerEntity target;

    public SeeScreen(PlayerEntity target) {
        super(Text.literal("InvSee"));
        this.target = target;
    }

    @Override
    public void render(DrawContext c, int mouseX, int mouseY, float delta) {
        super.render(c, mouseX, mouseY, delta);
        c.drawCenteredTextWithShadow(textRenderer, target.getName().getString() + "  " + Math.round(target.getHealth()) + " Leben",
                width / 2, height / 2 - 60, 0xFFFFD021);
        EquipmentSlot[] slots = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET,
                EquipmentSlot.MAINHAND, EquipmentSlot.OFFHAND};
        for (int i = 0; i < slots.length; i++) {
            ItemStack s = target.getEquippedStack(slots[i]);
            int y = height / 2 - 42 + i * 18;
            c.drawItem(s, width / 2 - 70, y);
            c.drawTextWithShadow(textRenderer, s.isEmpty() ? Text.literal("-") : s.getName(), width / 2 - 48, y + 4, 0xFFFFFFFF);
        }
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
