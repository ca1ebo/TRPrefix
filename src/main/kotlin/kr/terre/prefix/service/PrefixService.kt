package kr.terre.prefix.service

import kr.hqservice.framework.bukkit.core.component.module.Setup
import kr.hqservice.framework.bukkit.core.component.module.Teardown
import kr.hqservice.framework.global.core.component.Service
import kr.terre.prefix.data.PrefixData
import java.util.UUID

@Service
class PrefixService(
    private val prefixData: PrefixData
) {
    private val playerPrefixes = mutableMapOf<UUID, String>()

    private var isChanged = false

    @Setup
    fun load() {
        val config = prefixData.config
        config.getKeys().forEach { key ->
            val uuid = try { UUID.fromString(key) } catch (e: Exception) { null } ?: return@forEach
            val prefix = config.getString(key) ?: return@forEach
            playerPrefixes[uuid] = prefix
        }
    }

    @Teardown
    fun teardown() {
        if (isChanged) {
            saveData()
        }
    }

    fun setPrefix(uuid: UUID, prefix: String) {
        playerPrefixes[uuid] = prefix
        isChanged = true

        prefixData.config.set(uuid.toString(), prefix)
        prefixData.save()
    }

    fun removePrefix(uuid: UUID) {
        playerPrefixes.remove(uuid)
        isChanged = true

        prefixData.config.set(uuid.toString(), null)
        prefixData.save()
    }

    fun getPrefix(uuid: UUID): String? {
        return playerPrefixes[uuid]
    }

    fun saveData() {
        val config = prefixData.config
        config.getKeys().toList().forEach { config.set(it, null) }

        playerPrefixes.forEach { (uuid, prefix) ->
            config.set(uuid.toString(), prefix)
        }

        prefixData.save()
        isChanged = false
    }
}