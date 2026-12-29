package de.coldessential.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import de.coldessential.Config;
import net.minecraft.client.render.entity.ItemEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemEntityRenderer.class)
public class DroppedMixin {
    @org.spongepowered.asm.mixin.Unique
    private final java.util.Map<Object, Float> cold$sizes = new java.util.WeakHashMap<>();

    @Inject(method = "updateRenderState(Lnet/minecraft/entity/ItemEntity;Lnet/minecraft/client/render/entity/state/ItemEntityRenderState;F)V",
            at = @At("TAIL"), require = 0)
    private void cold$remember(net.minecraft.entity.ItemEntity entity,
            net.minecraft.client.render.entity.state.ItemEntityRenderState state, float delta, CallbackInfo ci) {
        cold$sizes.put(state, Config.data.dropSizes.getOrDefault(Config.id(entity.getStack()), 1f));
    }

    @Inject(method = "render(Lnet/minecraft/client/render/entity/state/ItemEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V", at = @At("HEAD"), require = 0)
    private void cold$before(CallbackInfo ci, @Local(argsOnly = true) MatrixStack m,
            @Local(argsOnly = true) net.minecraft.client.render.entity.state.ItemEntityRenderState state) {
        float s = Config.data.enabled ? cold$sizes.getOrDefault(state, 1f) : 1f;
        m.push();
        m.scale(s, s, s);
    }

    @Inject(method = "render(Lnet/minecraft/client/render/entity/state/ItemEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V", at = @At("RETURN"), require = 0)
    private void cold$after(CallbackInfo ci, @Local(argsOnly = true) MatrixStack m) {
        m.pop();
    }
}
