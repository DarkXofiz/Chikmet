package com.chikmet.client.mixin;

import com.chikmet.client.module.TriggerBot;
import com.chikmet.client.util.RaycastUtil;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class EntityRenderMixin {
    public EntityRenderMixin() {
        super();
    }

    @Inject(method = "getBoundingBox", at = @At("RETURN"), cancellable = true)
    private void onGetBoundingBox(CallbackInfoReturnable<Box> cir) {
        Entity entity = (Entity) (Object) this;
        if (!(entity instanceof PlayerEntity)) {
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.player == null || mc.player == entity) {
            return;
        }
        if (!((PlayerEntity) entity).isAlive()) {
            return;
        }
        if (!TriggerBot.j2da833) {
            return;
        }
        Box originalBox = cir.getReturnValue();
        RaycastUtil.dbb63aeb8(entity, originalBox);
        cir.setReturnValue(new Box(originalBox.maxX, originalBox.minZ, originalBox.minY, originalBox.minX, originalBox.maxZ + 1.8, originalBox.maxY));
    }
}
