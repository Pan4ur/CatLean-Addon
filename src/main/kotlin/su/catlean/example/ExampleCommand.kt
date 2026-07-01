package su.catlean.example

import su.catlean.api.addon.feature.AddonCommand
import su.catlean.api.addon.feature.AddonCommandContext

object ExampleCommand : AddonCommand("hello") {
    override fun execute(context: AddonCommandContext): Int {
        context.message("world!")
        return 1
    }
}
