package su.catlean.example

import su.catlean.api.addon.feature.AddonWidget
import su.catlean.api.addon.feature.AddonWidgetContext

//                                       add example-addon-widget.svg to \vector
object ExampleWidget : AddonWidget("example-addon-widget") {
    private val text = settings.string("text", "Addon")

    override fun render(context: AddonWidgetContext) {
        context.drawSingleLine(text.value)
    }
}
