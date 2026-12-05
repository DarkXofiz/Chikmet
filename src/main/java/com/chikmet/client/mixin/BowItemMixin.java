package com.chikmet.client.mixin;

import com.chikmet.client.module.FastAttack;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.FireworkRocketItem;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.util.ActionResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FireworkRocketItem.class)
public class BowItemMixin {
    public BowItemMixin() {
        super();
    }

    @Inject(method = "useOnBlock", at = @At("HEAD"), cancellable = true)
    private void onUseOnBlock(ItemUsageContext context, CallbackInfoReturnable<ActionResult> cir) {
        if (FastAttack.j2f6bf484 == null || !FastAttack.j2f6bf484.d56f09821()) {
            return;
        }
        PlayerEntity player = context.getPlayer();
        if (player == null) {
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.options != null) {
            float mouseSensitivity = mc.options.getMouseSensitivity().getValue().floatValue();
            float f = mouseSensitivity * 0.6f + 0.2f;
            float step = f * f * f * 8.0f * 0.15f;
            float yaw = player.getYaw();
            float pitch = player.getPitch();
            float randYaw = (float) ((Math.random() - 0.5) * 1.5);
            float randPitch = (float) ((Math.random() - 0.5) * 1.5);
            randYaw -= randYaw % step;
            randPitch -= randPitch % step;
            player.setYaw(yaw + randYaw);
            player.setPitch(pitch + randPitch);
            cir.setReturnValue(ActionResult.SUCCESS);
        }
    }
}
