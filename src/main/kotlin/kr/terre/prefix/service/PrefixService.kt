package kr.terre.prefix.service

import kr.hqservice.framework.global.core.component.Service
import kr.terre.prefix.data.PrefixData
import java.util.UUID

@Service
class PrefixService(
    private val prefixData: PrefixData
) {
    private val playerPrefixes = mutableMapOf<UUID, String>()
    private var isChanged = false

    fun load() {
        val config = prefixData.config

        config.getKeys().forEach { key ->
            val uuid = runCatching { UUID.fromString(key) }.getOrNull()
                ?: return@forEach

            val prefix = config.getString(key)
            playerPrefixes[uuid] = prefix
        }
    }

    fun setPrefix(uuid: UUID, prefix: String) {
        playerPrefixes[uuid] = prefix
        isChanged = true
    }

    fun removePrefix(uuid: UUID) {
        playerPrefixes.remove(uuid)
        isChanged = true
    }

    fun getPrefix(uuid: UUID): String? {
        return playerPrefixes[uuid]
    }

    fun save() {
        if (!isChanged) return

        val config = prefixData.config

        config.getKeys()
            .toList()
            .forEach { config.set(it, null) }

        playerPrefixes.forEach { (uuid, prefix) ->
            config.set(uuid.toString(), prefix)
        }

        prefixData.save()
        isChanged = false
    }
}
