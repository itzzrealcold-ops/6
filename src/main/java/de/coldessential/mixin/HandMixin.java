package de.coldessential.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import de.coldessential.Config;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public class HandMixin {
    @Inject(method = "renderFirstPersonItem", at = @At("HEAD"), require = 0)
    private void cold$before(CallbackInfo ci, @Local(argsOnly = true) MatrixStack m, @Local(argsOnly = true) Hand hand, @Local(argsOnly = true) net.minecraft.item.ItemStack stack) {
        float s = Config.data.enabled && !stack.isEmpty() ? Config.data.handSizes.getOrDefault(Config.id(stack), 1f) : 1f;
        float side = hand == Hand.MAIN_HAND ? 1f : -1f;
        m.push();
        m.translate(side * 0.56f, -0.52f, -0.72f);
        m.scale(s, s, s);
        m.translate(-side * 0.56f, 0.52f, 0.72f);
    }

    @Inject(method = "renderFirstPersonItem", at = @At("RETURN"), require = 0)
    private void cold$after(CallbackInfo ci, @Local(argsOnly = true) MatrixStack m) {
        m.pop();
    }
}
