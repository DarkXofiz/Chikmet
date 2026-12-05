package com.chikmet.client;

import com.chikmet.client.gui.ClickGuiScreen;
import com.chikmet.client.module.ColorTheme;
import com.chikmet.client.module.Module;
import com.chikmet.client.module.ModuleManager;
import com.chikmet.client.util.ColorUtil;
import com.chikmet.client.util.MathUtil;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import org.lwjgl.glfw.GLFW;

public class ChikmetClient implements ClientModInitializer {
    public static final String MOD_ID = "chikmet";
    public static ChikmetClient INSTANCE;

    public ModuleManager j26b605c4;
    public ClickGuiScreen jc88a7e12;
    public boolean j35de63;
    private boolean j33c1d3;
    private boolean j3439f3;
    private boolean j34b213;
    private final boolean[] j635ed26;
    private final boolean[] j61a3283;

    public ChikmetClient() {
        this.j35de63 = false;
        this.j33c1d3 = false;
        this.j3439f3 = false;
        this.j34b213 = false;
        this.j635ed26 = new boolean[8];
        this.j61a3283 = new boolean[512];
    }

    @Override
    public void onInitializeClient() {
        MathUtil.d17b019ee();
        INSTANCE = this;
        this.j26b605c4 = new ModuleManager();
        this.jc88a7e12 = new ClickGuiScreen();
        ClientTickEvents.END_CLIENT_TICK.register(this::onEndTick);
        ClientTickEvents.START_CLIENT_TICK.register(this::onStartTick);
        ClientLifecycleEvents.CLIENT_STOPPING.register(ChikmetClient::onClientStopping);
        WorldRenderEvents.END.register(this::onRenderWorldEnd);
        ClientTickEvents.END_CLIENT_TICK.register(new ColorUtil());
    }

    private static MinecraftClient getMc() {
        return MinecraftClient.getInstance();
    }

    private static boolean isKeyOrMouseDown(long windowHandle, int keyCode) {
        if (keyCode < 0) {
            return GLFW.glfwGetMouseButton(windowHandle, -keyCode - 1000) == 1;
        }
        if (keyCode > 0) {
            return GLFW.glfwGetKey(windowHandle, keyCode) == 1;
        }
        return false;
    }

    private static boolean isGuiKeyPressed(MinecraftClient client) {
        ColorTheme theme = ColorTheme.getInstance();
        if (theme == null) {
            return false;
        }
        long handle = client.getWindow().getHandle();
        if (!isKeyOrMouseDown(handle, (int) theme.guiKeySetting.getValue())) {
            return false;
        }
        int rightKey = (int) theme.guiKeyRSetting.getValue();
        if (rightKey == 0) {
            return true;
        }
        return isKeyOrMouseDown(handle, rightKey);
    }

    private void onRenderWorldEnd(WorldRenderContext context) {
        if (this.j35de63) {
            return;
        }
        float tickDelta = context.tickDelta();
        if (this.j26b605c4 != null) {
            for (Module module : this.j26b605c4.d533c1b0()) {
                if (!module.isEnabled()) continue;
                module.d3fd64b48(tickDelta);
            }
        }
    }

    private static void onClientStopping(MinecraftClient client) {
    }

    private void onStartTick(MinecraftClient client) {
        if (this.j35de63) {
            return;
        }
        if (client.player == null || client.currentScreen != null) {
            return;
        }
        this.j34b213 = (client.world != null);
        if (this.j26b605c4 != null) {
            for (Module module : this.j26b605c4.d533c1b0()) {
                if (!module.isEnabled()) continue;
                module.ddfbe798e();
            }
        }
    }

    private void onEndTick(MinecraftClient client) {
        if (client.currentScreen == this.jc88a7e12 && GLFW.glfwGetKey(client.getWindow().getHandle(), 256) == 1) {
            client.setScreen(null);
        }
        if (this.j35de63 || client.player == null) {
            return;
        }
        this.j34b213 = (client.world != null);
        boolean guiPressed = isGuiKeyPressed(client);
        if (guiPressed && !this.j33c1d3) {
            if (client.currentScreen == null) {
                client.setScreen(this.jc88a7e12);
            } else if (client.currentScreen instanceof ClickGuiScreen) {
                client.currentScreen.close();
            }
        }
        this.j33c1d3 = guiPressed;
        if (client.currentScreen == null && this.j26b605c4 != null) {
            boolean middleClick = GLFW.glfwGetMouseButton(client.getWindow().getHandle(), 2) == 1;
            if (middleClick) {
                if (!this.j3439f3) {
                    for (Module module : this.j26b605c4.d533c1b0()) {
                        if (!module.j2c4023f7) continue;
                        module.toggle();
                    }
                }
            }
            this.j3439f3 = middleClick;
            for (Module module : this.j26b605c4.d533c1b0()) {
                int bind = module.d571e72c1();
                if (bind >= 0 || (bind = -bind - 1000) < 0 || bind >= this.j635ed26.length) continue;
                boolean isDown = GLFW.glfwGetMouseButton(client.getWindow().getHandle(), bind) == 1;
                if (isDown && !this.j635ed26[bind] && !module.d96e54558()) {
                    module.toggle();
                }
                this.j635ed26[bind] = isDown;
            }
        }
        this.handleKeyboardBinds(client);
    }

    private void handleKeyboardBinds(MinecraftClient client) {
        if (this.j26b605c4 != null) {
            for (Module module : this.j26b605c4.d533c1b0()) {
                int key = module.d571e72c1();
                if (key <= 0 || key >= this.j61a3283.length) continue;
                boolean isDown = GLFW.glfwGetKey(client.getWindow().getHandle(), key) == 1;
                if (isDown && !this.j61a3283[key] && !module.d96e54558()) {
                    module.toggle();
                }
                this.j61a3283[key] = isDown;
            }
        }
    }
}
