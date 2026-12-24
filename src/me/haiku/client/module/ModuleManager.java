package me.haiku.client.module;

import me.haiku.client.HaikuClient;
import me.haiku.client.module.modules.combat.*;
import me.haiku.client.module.modules.movement.*;
import me.haiku.client.module.modules.player.*;
import me.haiku.client.module.modules.exploit.*;
import me.haiku.client.module.modules.render.*;
import me.haiku.client.module.modules.world.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ModuleManager {
    private final List<Module> modules = new ArrayList<>();

    public void init() {
        register(new KillAura());
        register(new AimAssist());
        register(new Velocity());
        register(new Criticals());
        register(new AutoClicker());
        register(new Reach());
        register(new AutoArmor());
        register(new AutoPot());
        register(new AutoSoup());
        register(new AntiBot());
        register(new TargetStrafe());

        register(new Speed());
        register(new Fly());
        register(new LongJump());
        register(new Step());
        register(new Scaffold());
        register(new NoSlow());
        register(new Sprint());
        register(new Jesus());
        register(new HighJump());
        register(new SafeWalk());

        register(new ESP());
        register(new Tracers());
        register(new StorageESP());
        register(new FullBright());
        register(new ChinaHat());
        register(new TargetHUD());
        register(new ArrayList());
        register(new Nametags());
        register(new ItemESP());
        register(new HoleESP());
        register(new Freecam());

        register(new NoFall());
        register(new ChestStealer());
        register(new InventoryManager());
        register(new AutoTool());
        register(new FastPlace());
        register(new FastBreak());
        register(new AntiAFK());
        register(new Derp());
        register(new Blink());
        register(new Phase());
        register(new Timer());

        register(new XRay());
        register(new Nuker());
        register(new BedAura());
        register(new Fucker());
        register(new AutoMine());

        register(new Disabler());
        register(new PingSpoof());
        register(new FakeLag());
        register(new Faker());
        register(new ServerCrasher());
        register(new Plugins());
        register(new HackerDetector());
    }

    public void register(Module module) {
        modules.add(module);
    }

    public List<Module> getModules() {
        return modules;
    }

    public List<Module> getModulesByCategory(Category category) {
        return modules.stream().filter(m -> m.getCategory() == category).collect(Collectors.toList());
    }

    public Module getModuleByName(String name) {
        for (Module m : modules) {
            if (m.getName().equalsIgnoreCase(name)) return m;
        }
        return null;
    }

    public <T extends Module> T getModule(Class<T> clazz) {
        for (Module m : modules) {
            if (clazz.isInstance(m)) return clazz.cast(m);
        }
        return null;
    }

    public void onUpdate() {
        for (Module m : modules) {
            if (m.isEnabled()) m.onUpdate();
        }
    }

    public void onRender2D(float partialTicks) {
        for (Module m : modules) {
            if (m.isEnabled()) m.onRender2D(partialTicks);
        }
    }

    public void onRender3D(float partialTicks) {
        for (Module m : modules) {
            if (m.isEnabled()) m.onRender3D(partialTicks);
        }
    }
}
