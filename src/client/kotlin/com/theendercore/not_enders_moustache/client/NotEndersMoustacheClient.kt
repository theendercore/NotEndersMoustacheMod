package com.theendercore.not_enders_moustache.client

import me.fzzyhmstrs.fzzy_config.api.ConfigApi
import me.fzzyhmstrs.fzzy_config.api.RegisterType
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback
import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey
import net.minecraft.client.model.player.PlayerModel
import net.minecraft.client.renderer.entity.RenderLayerParent
import net.minecraft.client.renderer.entity.state.AvatarRenderState
import net.minecraft.resources.Identifier
import net.minecraft.world.entity.EntityType
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import com.theendercore.not_enders_moustache.client.config.NEMMConfig
import com.theendercore.not_enders_moustache.client.model.player.EnderMoustacheModel
import com.theendercore.not_enders_moustache.client.renderer.entity.layers.EnderMoustacheLayer

object NotEndersMoustacheClient {
    const val MODID = "not_enders_moustache"

    @JvmField
    val log: Logger = LoggerFactory.getLogger(MODID)

    @JvmField
    val MOUSTACHE_KEY = RenderStateDataKey.create<Boolean> { "$MODID:moustache" }

    @JvmField
    var config = ConfigApi.registerAndLoadConfig(::NEMMConfig, RegisterType.CLIENT)

    fun init() {
        EntityModelLayerRegistry.registerModelLayer(EnderMoustacheModel.ID, EnderMoustacheModel::layer)
        LivingEntityFeatureRendererRegistrationCallback.EVENT.register { type, renderer, helper, context ->
            if (type == EntityType.PLAYER || type == EntityType.MANNEQUIN) helper.register(
                EnderMoustacheLayer(renderer as RenderLayerParent<AvatarRenderState, PlayerModel>, context.modelSet)
            )
        }
    }


    fun id(namespace: String, path: String): Identifier = Identifier.fromNamespaceAndPath(namespace, path)
    fun mc(path: String): Identifier = Identifier.withDefaultNamespace(path)

    @JvmStatic
    fun id(path: String) = id(MODID, path)

}