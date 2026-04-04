package kr.terre.prefix.placeholder.module

import kr.hqservice.framework.bukkit.core.component.module.Module
import kr.hqservice.framework.bukkit.core.component.module.Setup
import kr.hqservice.framework.bukkit.core.component.registry.PluginDepend
import kr.terre.prefix.placeholder.PrefixPlaceholder
import org.bukkit.plugin.PluginManager

@PluginDepend(["PlaceholderAPI"])
@Module
class PlaceholderModule(
    private val pluginManager: PluginManager,
    private val prefixPlaceholder: PrefixPlaceholder
) {
    @Setup
    fun setup() {
        if (pluginManager.getPlugin("PlaceholderAPI") != null) {
            prefixPlaceholder.register()
        }
    }
}