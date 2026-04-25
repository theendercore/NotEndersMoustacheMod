package com.theendercore.not_enders_moustache.mixin.client;

import net.minecraft.world.item.component.ResolvableProfile;
import org.spongepowered.asm.mixin.gen.Invoker;

@org.spongepowered.asm.mixin.Mixin(net.minecraft.world.entity.decoration.Mannequin.class)
public interface MannequinAccessor {
    @Invoker("getProfile")
    ResolvableProfile em_getProfile();
}
