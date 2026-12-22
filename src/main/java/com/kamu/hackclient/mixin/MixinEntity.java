package com.kamu.hackclient.mixin;

import com.kamu.hackclient.HackClient;
import com.kamu.hackclient.modul.Module;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public class MixinEntity {
    @Inject(method = "setVelocity", at = @At("HEAD"), cancellable = true)
    private void onSetVelocity(double x, double y, double z, CallbackInfo ci) {
        Module v = HackClient.moduleManager.get("Velocity");
        if (v != null && v.isEnabled()) {
            ((Entity)(Object)this).setVelocity(x * 0.5, y, z * 0.5);
            ci.cancel();
        }
    }
}
