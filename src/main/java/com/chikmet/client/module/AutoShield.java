package com.chikmet.client.module;

import com.chikmet.client.setting.BooleanSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.AxeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ShieldItem;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Box;

import java.util.List;

public class AutoShield extends Module {
    private final BooleanSetting enabledSetting;
    private long lastBreakTime;
    private int prevSlot;

    public AutoShield() {
        super("Auto Shield", Module.Kind.jc82fd48a);
        this.enabledSetting = new BooleanSetting("Auto Shield", false);
        this.prevSlot = -1;
        this.addSetting(this.enabledSetting);
    }

    @Override
    public void onRender(float tickDelta) {
        if (!this.enabledSetting.getValue()) {
            return;
        }

        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) {
            return;
        }

        long now = System.currentTimeMillis();
        if (now - this.lastBreakTime < 40L) {
            return;
        }

        if (isOffhandShield(mc.player)) {
            return;
        }

        PlayerEntity target = getTargetHoldingShield(mc);
        if (target == null) {
            this.prevSlot = -1;
            return;
        }

        try {
            PlayerInventory inv = mc.player.getInventory();
            int axeSlot = findAxeSlot(inv);
            if (axeSlot < 0) {
                return;
            }

            int originalSlot = inv.selectedSlot;
            inv.selectedSlot = axeSlot;
            try {
                mc.player.swingHand(Hand.MAIN_HAND);
            } finally {
                inv.selectedSlot = originalSlot;
            }

            this.prevSlot = originalSlot;
            this.lastBreakTime = now;
        } catch (Throwable t) {
            this.prevSlot = -1;
        }
    }

    private static boolean isOffhandShield(PlayerEntity player) {
        ItemStack offhand = player.getOffHandStack();
        return isShield(offhand.getItem());
    }

    private static boolean isShield(Item item) {
        return item instanceof ShieldItem || (item != null && item.getClass().getName().endsWith("ShieldItem"));
    }

    private static boolean isAxe(Item item) {
        return item instanceof AxeItem || (item != null && item.getClass().getName().endsWith("AxeItem"));
    }

    private static int findAxeSlot(PlayerInventory inv) {
        for (int i = 0; i < 9 && i < inv.main.size(); i++) {
            ItemStack stack = inv.main.get(i);
            if (stack != null && isAxe(stack.getItem())) {
                return i;
            }
        }
        return -1;
    }

    private static PlayerEntity getTargetHoldingShield(MinecraftClient mc) {
        PlayerEntity player = mc.player;
        if (player == null || mc.world == null) return null;

        Box searchBox = new Box(
            player.getX() - 6.0, player.getY() - 6.0, player.getZ() - 6.0,
            player.getX() + 6.0, player.getY() + 6.0, player.getZ() + 6.0
        );

        List<Entity> nearbyEntities = mc.world.getOtherEntities(player, searchBox);
        PlayerEntity closestTarget = null;
        double closestDistSq = Double.MAX_VALUE;

        for (Entity e : nearbyEntities) {
            if (!(e instanceof PlayerEntity)) continue;
            PlayerEntity otherPlayer = (PlayerEntity) e;
            if (otherPlayer == player || TargetValidator.dda160347(otherPlayer) || !isOffhandShield(otherPlayer)) {
                continue;
            }

            double distSq = player.squaredDistanceTo(otherPlayer);
            if (distSq < closestDistSq) {
                closestDistSq = distSq;
                closestTarget = otherPlayer;
            }
        }

        return closestTarget;
    }
}
