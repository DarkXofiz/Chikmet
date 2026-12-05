package com.chikmet.client.mixin;

import com.chikmet.client.module.FastAttack;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.item.BowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerInteractionManager.class)
public abstract class EntityInteractionMixin {
    public EntityInteractionMixin() {
        super();
    }

    @Inject(method = "interactBlock", at = @At("HEAD"), cancellable = true)
    private void onInteractBlock(ClientPlayerEntity player, Hand hand, BlockHitResult hitResult, CallbackInfoReturnable<ActionResult> cir) {
        if (FastAttack.j2f6bf484 == null || !FastAttack.j2f6bf484.d56f09821()) {
            return;
        }
        if (player == null) {
            return;
        }
        ItemStack stack = player.getStackInHand(hand);
        if (stack == null || !(stack.getItem() instanceof BowItem)) {
            return;
        }
        cir.setReturnValue(ActionResult.SUCCESS);
    }
}
