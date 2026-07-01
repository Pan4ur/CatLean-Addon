package su.catlean.example

import net.minecraft.network.protocol.game.ClientboundSetTimePacket
import su.catlean.api.addon.feature.AddonModule
import su.catlean.api.event.events.network.ReceivePacket
import su.catlean.api.event.events.player.PlayerUpdateEvent
import su.catlean.gofra.Flow

object ExampleModule : AddonModule("example-module", "misc", listOf("eam")) {
    private var int by setting("int", 0, 0..100000)
    private var float by setting("float", 0.1f, 0f..1f)
    private var boolean by setting("boolean", true)
    private var string by setting("string", "Addon")
    private var mode by setting("mode", Mode.MODE_1)

    private enum class Mode {
        MODE_1, MODE_2, MODE_3
    }

    override fun onEnable() {
        message("on enable")
    }

    override fun onDisable() {
        message("on disable")
    }

    @Flow
    private fun onPlayerUpdate(event: PlayerUpdateEvent) = message(player.tickCount)

    @Flow
    private fun onPacketReceive(event: ReceivePacket) {
        val packet = event.packet
        if (packet is ClientboundSetTimePacket)
            if (boolean) {
                event.cancel()
            }
    }
}
