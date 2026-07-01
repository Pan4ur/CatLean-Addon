package su.catlean.example

import net.minecraft.client.Minecraft
import net.minecraft.network.chat.Component

val player
    get() = Minecraft.getInstance().player!!

val world
    get() = Minecraft.getInstance().level!!

fun message(s: Any) = player.sendSystemMessage(Component.literal(s.toString()))