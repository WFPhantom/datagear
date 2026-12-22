package dev.wfphantom.datagear.loader

import dev.wfphantom.datagear.DataGearCommon
import dev.wfphantom.datagear.engine.ModifierEngine
import dev.wfphantom.datagear.loader.DataGearResourceLoader.applyAndRefresh
import dev.wfphantom.datagear.loader.DataGearResourceLoader.reload
import net.minecraft.resources.Identifier
import net.minecraft.server.packs.resources.ResourceManagerReloadListener
import net.neoforged.neoforge.common.NeoForge.EVENT_BUS
import net.neoforged.neoforge.event.AddServerReloadListenersEvent
import net.neoforged.neoforge.event.OnDatapackSyncEvent
import net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerLoggedInEvent
import net.neoforged.neoforge.event.server.ServerStartedEvent

object DataGearResourceLoaderRegister {
    private val logger = DataGearCommon.logger
    fun register() {
        EVENT_BUS.addListener { event: AddServerReloadListenersEvent -> event.addListener(Identifier.parse("datagear:resource_loader"), ResourceManagerReloadListener(::reload)) }
        EVENT_BUS.addListener { event: ServerStartedEvent ->
            logger.info("DataGear: Server started, applying modifiers...")
            applyAndRefresh(event.server)
        }
        EVENT_BUS.addListener { event: OnDatapackSyncEvent ->
            if (event.player == null) {
                logger.info("DataGear: Datapack reload complete, applying modifiers...")
                applyAndRefresh(event.playerList.server)
            }
        }
        EVENT_BUS.addListener { event: PlayerLoggedInEvent ->
            val player = event.entity
            ModifierEngine.applyPerInstanceModifiers(player)
        }
    }
}