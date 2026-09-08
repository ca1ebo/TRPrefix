package kr.terre.prefix.module

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kr.hqservice.framework.bukkit.core.HQBukkitPlugin
import kr.hqservice.framework.bukkit.core.component.module.Module
import kr.hqservice.framework.bukkit.core.component.module.Setup
import kr.hqservice.framework.bukkit.core.component.module.Teardown
import kr.hqservice.framework.bukkit.core.coroutine.bukkitDelay
import kr.hqservice.framework.bukkit.core.coroutine.element.TeardownOptionCoroutineContextElement
import kr.terre.prefix.service.PrefixService

@Module
class PrefixModule(
    private val plugin: HQBukkitPlugin,
    private val prefixService: PrefixService
) {

    @Setup
    fun setup() {
        prefixService.load()

        plugin.launch(
            Dispatchers.IO + TeardownOptionCoroutineContextElement(true)
        ) {
            while (isActive) {
                bukkitDelay(1200) // 1분
                prefixService.save()
            }
        }
    }

    @Teardown
    fun teardown() {
        prefixService.save()
    }
}
