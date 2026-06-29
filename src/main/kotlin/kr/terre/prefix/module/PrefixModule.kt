package kr.terre.prefix.module

import kr.hqservice.framework.global.core.component.Component
import kr.hqservice.framework.global.core.component.HQModule
import kr.terre.prefix.service.PrefixService

@Component
class PrefixModule(
    private val prefixService: PrefixService
) : HQModule {

    override fun onEnable() {
        prefixService.load()
    }

    override fun onDisable() {
        prefixService.saveData()
    }
}