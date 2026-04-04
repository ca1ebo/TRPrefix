package kr.terre.prefix.placeholder

import kr.hqservice.framework.bukkit.core.component.registry.PluginDepend
import kr.hqservice.framework.global.core.component.Bean
import kr.terre.prefix.service.PrefixService
import me.clip.placeholderapi.expansion.PlaceholderExpansion
import org.bukkit.OfflinePlayer

@PluginDepend(["PlaceholderAPI"])
@Bean
class PrefixPlaceholder(
    private val prefixService: PrefixService
) : PlaceholderExpansion() {

    override fun getIdentifier(): String = "trprefix"

    override fun getAuthor(): String = "TeRRe"

    override fun getVersion(): String = "1.0.0"

    override fun persist(): Boolean = true

    override fun onRequest(player: OfflinePlayer?, params: String): String? {
        if (player == null) return null
        return if (params.equals("name", ignoreCase = true)) {
            val prefix = prefixService.getPrefix(player.uniqueId) ?: return ""
            return "$prefix "
        } else {
            null
        }
    }
}