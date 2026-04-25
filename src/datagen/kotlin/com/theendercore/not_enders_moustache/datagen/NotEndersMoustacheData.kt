package com.theendercore.not_enders_moustache.datagen

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider
import net.minecraft.core.Holder
import net.minecraft.core.HolderLookup
import net.minecraft.core.HolderLookup.RegistryLookup
import net.minecraft.core.RegistrySetBuilder
import com.theendercore.not_enders_moustache.client.NotEndersMoustacheClient
import com.theendercore.not_enders_moustache.client.NotEndersMoustacheClient.log
import com.theendercore.not_enders_moustache.datagen.assets.EnLangProvider
import java.util.concurrent.CompletableFuture


object NotEndersMoustacheData : DataGeneratorEntrypoint {

    override fun getEffectiveModId(): String = NotEndersMoustacheClient.MODID

    override fun onInitializeDataGenerator(gen: FabricDataGenerator) {
        val pack = gen.createPack()
        log.info("Running \"${gen.modContainer.metadata.name}\" Datagen!")

        // Assets
        pack.addProvider(::EnLangProvider)
        // Data
        pack.addProvider(::RegistryProvider)
    }

    override fun buildRegistry(gen: RegistrySetBuilder) {
    }

    class RegistryProvider(o: FabricDataOutput, p: CompletableFuture<HolderLookup.Provider>) :
        FabricDynamicRegistryProvider(o, p) {

        override fun getName(): String = "Registry Gen"

        override fun configure(provider: HolderLookup.Provider, entries: Entries) {
        }

        fun <T : Any> Entries.addEverything(registry: RegistryLookup<T>): MutableList<Holder<T>> {
            return registry.listElementIds().map { add(registry, it) }.toList()
        }

    }
}