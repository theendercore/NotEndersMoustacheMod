@file:Suppress("unused")

package com.theendercore.not_enders_moustache.client.util

import net.fabricmc.loader.api.FabricLoader
import net.minecraft.core.Holder
import net.minecraft.core.Registry
import net.minecraft.resources.Identifier
import net.minecraft.resources.ResourceKey
import net.minecraft.tags.TagKey
import net.minecraft.world.entity.Avatar
import net.minecraft.world.entity.decoration.Mannequin
import com.theendercore.not_enders_moustache.client.NotEndersMoustacheClient.config
import com.theendercore.not_enders_moustache.mixin.client.MannequinAccessor


fun isDev() = FabricLoader.getInstance().isDevelopmentEnvironment

const val ENDER_UUID = "022e8cd8-4ecf-4416-b0e8-3bfba11498f0"

fun isEnder(player: Avatar): Boolean {
    val uuid =
        if (player is Mannequin) (player as MannequinAccessor).em_getProfile().partialProfile().id
        else player.getUUID()
    return (uuid.toString() == ENDER_UUID || (config.renderInDev && isDev()))
}

fun <V : Any, T : V> Registry<V>.register(id: Identifier, entry: T): T = Registry.register(this, id, entry)
fun <V : Any, T : V> Registry<T>.registerHolder(id: Identifier, entry: T): Holder.Reference<T> =
    Registry.registerForHolder(this, id, entry)

fun <T : Any, R : Registry<T>> ResourceKey<R>.tag(id: Identifier): TagKey<T> = TagKey.create(this, id)
fun <T : Any, R : Registry<T>> ResourceKey<R>.key(id: Identifier): ResourceKey<T> = ResourceKey.create(this, id)
