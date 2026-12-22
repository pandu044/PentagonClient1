package com.kamu.hackclient.modul;

import com.kamu.hackclient.modul.combat.*;
import com.kamu.hackclient.modul.movement.*;
import com.kamu.hackclient.modul.render.*;
import com.kamu.hackclient.modul.player.*;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix4f;
import java.util.*;

public class ModuleManager {
    private final List<Module> modules = new ArrayList<>();

    public ModuleManager() {
        modules.add(new KillAura());
        modules.add(new TriggerBot());
        modules.add(new Velocity());
        modules.add(new Fly());
        modules.add(new Speed());
        modules.add(new NoFall());
        modules.add(new ESP());
        modules.add(new Tracers());
        modules.add(new Fullbright());
        modules.add(new AutoTotem());
        modules.add(new FastPlace());
    }

    public void onTick() {
        for (Module m : modules) if (m.isEnabled()) m.onTick();
    }

    public void onRender(MatrixStack ms, VertexConsumerProvider consumers, float tickDelta, Matrix4f proj) {
        for (Module m : modules) if (m.isEnabled()) m.onRender(ms, consumers, tickDelta, proj);
    }

    public List<Module> getAll() { return modules; }
    public Module get(String name) {
        for (Module m : modules) if (m.getName().equalsIgnoreCase(name)) return m;
        return null;
    }
    public List<Module> getByCategory(String cat) {
        List<Module> out = new ArrayList<>();
        for (Module m : modules) if (m.getCategory().equalsIgnoreCase(cat)) out.add(m);
        return out;
    }
}
