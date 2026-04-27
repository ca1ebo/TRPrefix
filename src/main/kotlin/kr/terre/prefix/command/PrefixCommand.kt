package kr.terre.prefix.command

import kr.hqservice.framework.bukkit.core.extension.colorize
import kr.hqservice.framework.command.ArgumentLabel
import kr.hqservice.framework.command.Command
import kr.hqservice.framework.command.CommandExecutor
import kr.terre.prefix.service.PrefixService
import org.bukkit.command.CommandSender
import org.bukkit.entity.Player

@Command(label = "칭호", isOp = true)
class PrefixCommand(
    private val prefixService: PrefixService
) {
    @CommandExecutor(label = "설정", description = "해당 플레이어의 칭호를 설정합니다.", priority = 1)
    fun setPrefix(
        sender: CommandSender,
        @ArgumentLabel("닉네임") target: Player,
        @ArgumentLabel("칭호") prefix: String
    ) {
        val coloredPrefix = prefix.colorize()
        prefixService.setPrefix(target.uniqueId, coloredPrefix)
        sender.sendMessage("§a${target.displayName}§r§a님의 칭호를 ${coloredPrefix}§r§a(으)로 설정하였습니다.")
    }

    @CommandExecutor(label = "초기화", description = "해당 플레이어의 칭호를 초기화합니다.", priority = 2)
    fun resetPrefix(
        sender: CommandSender,
        @ArgumentLabel("닉네임") target: Player
    ) {
        prefixService.removePrefix(target.uniqueId)
        sender.sendMessage("§a${target.displayName}§r§a님의 칭호가 초기화되었습니다.")
    }
}