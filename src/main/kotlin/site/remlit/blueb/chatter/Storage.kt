package site.remlit.blueb.chatter

import org.bukkit.NamespacedKey
import org.bukkit.OfflinePlayer
import org.bukkit.persistence.PersistentDataType

class Storage {
    companion object {
        private val chatterEnabled: NamespacedKey = NamespacedKey(Chatter.instance, "enabled")
        private val chatterSound: NamespacedKey = NamespacedKey(Chatter.instance, "sound")

        fun setEnabled(player: OfflinePlayer, value: Boolean) {
            if (player.player == null) throw Exception("Player cannot be null!")
            val pdc = player.player!!.persistentDataContainer
            pdc.set(chatterEnabled, PersistentDataType.BOOLEAN, value)
        }

        fun isEnabled(player: OfflinePlayer): Boolean {
            if (player.player == null) throw Exception("Player cannot be null!")
            val pdc = player.player!!.persistentDataContainer
            return pdc.get(chatterEnabled, PersistentDataType.BOOLEAN) ?: false
        }

        fun setSound(player: OfflinePlayer, value: ChatterSoundType) {
            if (player.player == null) throw Exception("Player cannot be null!")
            val pdc = player.player!!.persistentDataContainer
            pdc.set(chatterSound, PersistentDataType.STRING, value.name)
        }

        fun getSound(player: OfflinePlayer): ChatterSoundType? {
            if (player.player == null) throw Exception("Player cannot be null!")
            val pdc = player.player!!.persistentDataContainer
            val pdcr = pdc.get(chatterSound, PersistentDataType.STRING)
            return if (pdcr != null) ChatterSoundType.valueOf(pdcr) else null
        }
    }
}