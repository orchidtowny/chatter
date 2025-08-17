package site.remlit.blueb.chatter

import co.aikar.commands.BaseCommand
import co.aikar.commands.annotation.CommandAlias
import co.aikar.commands.annotation.Subcommand
import net.kyori.adventure.text.minimessage.MiniMessage
import org.bukkit.command.CommandSender
import org.bukkit.entity.Player
import site.remlit.blueb.chatter.util.inline.miniMessage

@CommandAlias("chatter")
class Command : BaseCommand() {
    @Subcommand("toggle")
    fun toggle(sender: CommandSender, args: Array<String>) {
        if (sender !is Player) return
        val isEnabled = Storage.isEnabled(sender)

        if (isEnabled) {
            Storage.setEnabled(sender, false)
            sender.sendMessage { miniMessage { "<yellow>Sounds will now play when you send messages" } }
        } else {
            Storage.setEnabled(sender, true)
            sender.sendMessage { miniMessage { "<yellow>Sounds will no longer play when you send messages" } }
        }
    }

    @Subcommand("sound")
    fun setSound(sender: CommandSender, args: Array<String>) {
        if (sender !is Player) return

    }
}