package com.theendercore.not_enders_moustache.client.renderer.entity.layers

import com.mojang.blaze3d.vertex.PoseStack
import net.minecraft.client.model.geom.EntityModelSet
import net.minecraft.client.model.player.PlayerModel
import net.minecraft.client.renderer.SubmitNodeCollector
import net.minecraft.client.renderer.entity.LivingEntityRenderer
import net.minecraft.client.renderer.entity.RenderLayerParent
import net.minecraft.client.renderer.entity.layers.RenderLayer
import net.minecraft.client.renderer.entity.state.AvatarRenderState
import net.minecraft.client.renderer.rendertype.RenderTypes
import com.theendercore.not_enders_moustache.client.NotEndersMoustacheClient
import com.theendercore.not_enders_moustache.client.NotEndersMoustacheClient.id
import com.theendercore.not_enders_moustache.client.model.player.EnderMoustacheModel

class EnderMoustacheLayer(parent: RenderLayerParent<AvatarRenderState, PlayerModel>, modelSet: EntityModelSet) :
    RenderLayer<AvatarRenderState, PlayerModel>(parent) {

    val model = EnderMoustacheModel(modelSet.bakeLayer(EnderMoustacheModel.ID))

    override fun submit(
        poseStack: PoseStack,
        collector: SubmitNodeCollector,
        lightCoords: Int,
        state: AvatarRenderState,
        yRot: Float, xRot: Float,
    ) {
        if (state.getDataOrDefault(NotEndersMoustacheClient.MOUSTACHE_KEY, false) && !state.isInvisible) {
            val overlay = LivingEntityRenderer.getOverlayCoords(state, 0.0f)
            collector.submitModel(
                model, state, poseStack,
                RenderTypes.entityCutoutNoCull(TEXTURE),
                lightCoords, overlay, state.outlineColor, null
            )
        }
    }

    companion object {
        val TEXTURE = id("textures/entity/ender_moustache.png")
    }
}