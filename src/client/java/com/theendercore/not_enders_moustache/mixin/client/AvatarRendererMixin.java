package com.theendercore.not_enders_moustache.mixin.client;

import net.minecraft.client.entity.ClientAvatarEntity;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.Avatar;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import com.theendercore.not_enders_moustache.client.NotEndersMoustacheClient;

import static com.theendercore.not_enders_moustache.client.util.HelpersKt.isEnder;


@Mixin(AvatarRenderer.class)
public class AvatarRendererMixin<AvatarlikeEntity extends Avatar & ClientAvatarEntity> {

    @Inject(
            method = "extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/entity/ClientAvatarEntity;showExtraEars()Z")
    )
    void extractMoustacheState(AvatarlikeEntity avatar, AvatarRenderState state, float f, CallbackInfo ci) {
        state.setData(NotEndersMoustacheClient.MOUSTACHE_KEY, isEnder(avatar));
    }
}
