package site.remlit.blueb.chatter

import org.bukkit.plugin.java.JavaPlugin

class Chatter : JavaPlugin() {
    override fun onEnable() {
        instance = this

        EventListener.register()
    }

    override fun onDisable() { }

    companion object {
        lateinit var instance: Chatter
    }
}
