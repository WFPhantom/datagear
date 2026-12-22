package dev.wfphantom.datagear

import dev.wfphantom.datagear.commands.DataGearCommandRegister
import dev.wfphantom.datagear.loader.DataGearResourceLoaderRegister
import net.neoforged.fml.common.Mod

@Mod("datagear")
object DataGear {
    init {
        DataGearCommon.initialize(
            registerResources = { DataGearResourceLoaderRegister.register() },
            registerCommands = { DataGearCommandRegister.register() }
        )
    }
}