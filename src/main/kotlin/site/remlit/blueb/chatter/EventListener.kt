package site.remlit.blueb.chatter

import io.papermc.paper.event.player.AsyncChatEvent
import net.kyori.adventure.key.Key
import net.kyori.adventure.sound.Sound
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer
import org.bukkit.Bukkit
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import java.lang.Thread.sleep
import kotlin.concurrent.thread
import kotlin.random.Random
import kotlin.random.nextLong

class EventListener : Listener {
    @EventHandler
    fun onAsyncChatEvent(e: AsyncChatEvent) {
        if (e.isCancelled) return
        if (!Storage.isEnabled(e.player)) return

        val sound = Storage.getSound(e.player)
        if (sound == null) return

        val text = PlainTextComponentSerializer.plainText().serialize(e.message())

        fun playSound() {
            sleep(Random.nextLong(1,5) * 1000)
            val mcSound = when (sound) {
                ChatterSoundType.ALLAY -> "minecraft:entity.allay.ambient_with_item"
                ChatterSoundType.BAT -> "minecraft:entity.bat.ambient"
                ChatterSoundType.BREEZE -> "minecraft:entity.breeze.idle_ground"
                ChatterSoundType.CAT -> "minecraft:entity.cat.ambient"
                ChatterSoundType.CHICKEN -> "minecraft:entity.chicken.ambient"
                ChatterSoundType.ENDERMAN -> "minecraft:entity.enderman.ambient"
                ChatterSoundType.FOX -> "minecraft:entity.fox.ambient"
                ChatterSoundType.FROG -> "minecraft:entity.frog.ambient"
                ChatterSoundType.PANDA -> "minecraft:entity.panda.ambient"
                ChatterSoundType.PARROT -> "minecraft:entity.parrot.ambient"
                ChatterSoundType.PHANTOM -> "minecraft:entity.cat.ambient"
                ChatterSoundType.SHEEP -> "minecraft:entity.sheep.ambient"
                ChatterSoundType.SILVERFISH -> "minecraft:entity.silverfish.ambient"
                ChatterSoundType.VILlAGER -> "minecraft:entity.villager.ambient"
                ChatterSoundType.WITCH -> "minecraft:entity.witch.ambient"
                ChatterSoundType.WOLF -> "minecraft:entity.wolf.ambient"
                ChatterSoundType.ZOMBIE -> "minecraft:entity.zombie.ambient"
            }
            Bukkit.getScheduler().runTask(Chatter.instance, Runnable {
                e.player.playSound(Sound.sound(Key.key(mcSound), Sound.Source.PLAYER, 0.8f, 0.8f))
            })
            sleep(Random.nextLong(1,5) * 1000)
        }

        thread(name = "Chatter Speak Thread") {
            playSound()
            if (text.length > 35) playSound()
            if (text.length > 65) playSound()
            if (text.length > 85) playSound()
            if (text.length > 105) playSound()
        }
    }

    companion object {
        fun register() {
            Chatter.instance.server.pluginManager.registerEvents(EventListener(), Chatter.instance)
        }
    }
}