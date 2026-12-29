package de.coldessential;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;

public class ColdEssential implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        Config.load();
        PauseButton.register();
        KeyBinding.Category category = KeyBinding.Category.create(Identifier.of("coldessential", "main"));
        // Anfangs keine Taste belegt
        KeyBinding open = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.coldessential.open", InputUtil.Type.KEYSYM, InputUtil.UNKNOWN_KEY.getCode(), category));
        KeyBinding see = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.coldessential.invsee", InputUtil.Type.KEYSYM, InputUtil.UNKNOWN_KEY.getCode(), category));
        net.fabricmc.fabric.api.event.player.AttackEntityCallback.EVENT.register((player, world, hand, entity, hit) -> {
            if (world.isClient() && Config.data.enabled && Config.data.effects
                    && player.getStackInHand(hand).isOf(net.minecraft.item.Items.MACE)) {
                net.minecraft.client.MinecraftClient.getInstance().particleManager
                        .addEmitter(entity, net.minecraft.particle.ParticleTypes.END_ROD);
            }
            return net.minecraft.util.ActionResult.PASS;
        });
        boolean[] dead = {false};
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;
            boolean now = client.player.isDead();
            if (now && !dead[0] && Config.data.enabled && Config.data.effects)
                client.player.playSound(net.minecraft.sound.SoundEvents.ENTITY_WITHER_SPAWN, 0.5f, 1.4f);
            dead[0] = now;
            while (see.wasPressed()) {
                if (Config.data.enabled && client.targetedEntity instanceof net.minecraft.entity.player.PlayerEntity p)
                    client.setScreen(new SeeScreen(p));
            }
        });
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (open.wasPressed()) client.setScreen(new MenuScreen());
        });
    }
}
