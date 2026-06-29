package kr.terre.prefix.data

import kr.hqservice.framework.bukkit.core.HQBukkitPlugin
import kr.hqservice.framework.global.core.component.Component
import kr.hqservice.framework.yaml.config.HQYamlConfiguration
import kr.hqservice.framework.yaml.config.impl.HQYamlConfigurationImpl
import java.io.File

@Component
class PrefixData(
    private val plugin: HQBukkitPlugin
) {
    private val file = File(plugin.dataFolder, "data.yml")
    val config: HQYamlConfiguration = HQYamlConfigurationImpl()

    init {
        if (!file.exists()) {
            file.parentFile.mkdirs()
            file.createNewFile()
        }
        config.load(file)
    }

    fun save() {
        config.save(file)
    }
}