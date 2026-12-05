package com.chikmet.client.mixin;

import net.minecraft.client.Mouse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Mouse.class)
public interface MouseScrollMixin {
    @Invoker("onMouseButton")
    void d6935ce85(long window, int button, int action, int mods);
}
