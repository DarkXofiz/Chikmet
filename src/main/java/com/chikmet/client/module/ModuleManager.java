package com.chikmet.client.module;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ModuleManager {
    private final List<Module> modules = new ArrayList<>();

    public ModuleManager() {
        this.modules.add(new AimAssist());
        this.modules.add(new TriggerBot());
        this.modules.add(new GameTimer());
        this.modules.add(new FastAttack());
        this.modules.add(new AutoShield());
        this.modules.add(new SelfDestruct());
        this.modules.add(new ColorTheme());
        this.modules.add(new TargetValidator());
    }

    public List<Module> getModules() {
        return this.modules;
    }

    public List<Module> d533c1b0() {
        return this.modules;
    }

    public List<Module> getModulesByCategory(Module.Kind kind) {
        return this.modules.stream()
            .filter(m -> m.getCategory() == kind)
            .collect(Collectors.toList());
    }

    public List<Module> d549c7de3(Module.Kind kind) {
        return getModulesByCategory(kind);
    }

    public Module getModuleByName(String name) {
        return this.modules.stream()
            .filter(m -> m.getName().equalsIgnoreCase(name))
            .findFirst()
            .orElse(null);
    }
}
