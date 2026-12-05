package com.chikmet.client.mixin;

import com.chikmet.client.module.TriggerBot;
import com.chikmet.client.util.RaycastUtil;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Box;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(EntityRenderDispatcher.class)
public class EntityRenderDispatcherMixin {
    public EntityRenderDispatcherMixin() {
        super();
    }

    @Redirect(method = "renderHitbox", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;getBoundingBox()Lnet/minecraft/util/math/Box;"))
    private Box d5a44813c(Entity entity) {
        if (!TriggerBot.j2e2053) {
            return entity.getBoundingBox();
        }
        Box box = RaycastUtil.d3e32ee23(entity);
        if (box != null) {
            return box;
        }
        return entity.getBoundingBox();
    }
}
