package com.chikmet.client.module;

import com.chikmet.client.setting.BooleanSetting;
import com.chikmet.client.setting.NumberSetting;
import com.chikmet.client.util.TimerUtil;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BowItem;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;

public class TriggerBot extends Module {
    public static TriggerBot instance;
    public static boolean j2da833;
    public static boolean j2e2053;

    public final BooleanSetting autoSwapSetting;
    public final BooleanSetting swordOnlySetting;
    public final NumberSetting rangeSetting;
    public final NumberSetting delaySetting;
    public final NumberSetting swapCooldownSetting;
    public final BooleanSetting teamCheckSetting;

    private final TimerUtil attackTimer;
    private final TimerUtil swapTimer;
    private final TimerUtil clickTimer;
    private int targetSlot;

    public TriggerBot() {
        super("TriggerBot", Module.Kind.jb6475520);
        this.attackTimer = new TimerUtil();
        this.swapTimer = new TimerUtil();
        this.clickTimer = new TimerUtil();
        this.targetSlot = -1;

        this.autoSwapSetting = new BooleanSetting("Auto Swap", true);
        this.swordOnlySetting = new BooleanSetting("Sword Only", false);
        this.rangeSetting = new NumberSetting("Range", 2.9, 1.0, 8.0, 0.1);
        this.delaySetting = new NumberSetting("Delay", 100.0, 0.0, 1000.0, 5.0);
        this.swapCooldownSetting = new NumberSetting("Swap Cooldown", 408.2, 0.0, 2000.0, 10.0);
        this.teamCheckSetting = new BooleanSetting("Team Check", false);

        this.addSetting(this.autoSwapSetting);
        this.addSetting(this.swordOnlySetting);
        this.addSetting(this.rangeSetting);
        this.addSetting(this.delaySetting);
        this.addSetting(this.swapCooldownSetting);
        this.addSetting(this.teamCheckSetting);

        TriggerBot.instance = this;
    }

    private boolean isHoldingBow() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return false;
        return mc.player.getInventory().getMainHandStack().getItem() instanceof BowItem;
    }

    @Override
    protected void onEnable() {
        j2da833 = true;
        j2e2053 = true;
        this.attackTimer.reset();
    }

    @Override
    protected void onDisable() {
        j2da833 = false;
        j2e2053 = false;
    }

    @Override
    public void onUpdate() {
        if (!this.isEnabled() || !this.attackTimer.hasTimeElapsed(this.delaySetting.getValue())) {
            return;
        }

        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) {
            return;
        }

        HitResult crosshairTarget = mc.crosshairTarget;
        if (!(crosshairTarget instanceof EntityHitResult)) {
            return;
        }

        Entity targetEntity = ((EntityHitResult) crosshairTarget).getEntity();
        if (targetEntity == null || mc.player.isRiding()) {
            return;
        }

        boolean isPlayer = targetEntity instanceof PlayerEntity;
        boolean isMob = targetEntity instanceof MobEntity;
        if (!isPlayer && !isMob) {
            return;
        }

        if (isPlayer) {
            PlayerEntity targetPlayer = (PlayerEntity) targetEntity;
            if (targetPlayer == mc.player || !targetPlayer.isAlive() || TargetValidator.dda160347(targetPlayer)) {
                return;
            }
        } else {
            LivingEntity targetLiving = (LivingEntity) targetEntity;
            if (!targetLiving.isAlive()) {
                return;
            }
        }

        if ((double) mc.player.distanceTo(targetEntity) > this.rangeSetting.getValue()) {
            return;
        }

        if (this.swordOnlySetting.getValue() && isHoldingBow()) {
            return;
        }

        if (this.clickTimer.hasTimeElapsed(50.0)) {
            if (this.autoSwapSetting.getValue()) {
                int swordSlot = -1;
                for (int i = 0; i < 9; i++) {
                    if (mc.player.getInventory().getStack(i).getItem() == Items.DIAMOND_SWORD ||
                        mc.player.getInventory().getStack(i).getItem() == Items.NETHERITE_SWORD ||
                        mc.player.getInventory().getStack(i).getItem() == Items.IRON_SWORD) {
                        swordSlot = i;
                        break;
                    }
                }
                if (swordSlot != -1 && mc.player.getInventory().selectedSlot != swordSlot &&
                    this.swapTimer.hasTimeElapsed(this.swapCooldownSetting.getValue())) {
                    this.targetSlot = mc.player.getInventory().selectedSlot;
                    mc.player.getInventory().selectedSlot = swordSlot;
                    this.swapTimer.reset();
                }
            }

            if (mc.player.getAttackCooldownProgress(0.5f) < 0.9f) {
                return;
            }

            if (mc.interactionManager != null) {
                mc.interactionManager.attackEntity(mc.player, targetEntity);
            }
            mc.player.swingHand(Hand.MAIN_HAND);
            this.attackTimer.reset();
            this.clickTimer.reset();
        }
    }

    public static boolean isTeamCheckEnabled() {
        if (TriggerBot.instance != null) {
            return TriggerBot.instance.teamCheckSetting.getValue();
        }
        return false;
    }
}
