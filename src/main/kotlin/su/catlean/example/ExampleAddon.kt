package su.catlean.example

import su.catlean.api.addon.CatLeanAddon
import su.catlean.api.addon.CatLeanApi

object ExampleAddon : CatLeanAddon {
    lateinit var api: CatLeanApi

    override fun onCatLeanAddon(api: CatLeanApi) {
        this.api = api

        api.registry.registerModule(ExampleModule)
        api.registry.registerCommand(ExampleCommand)
        api.registry.registerWidget(ExampleWidget)
        api.registry.registerAuraRotation(ExampleCustomRotation)

        api.logger("example").info("Example addon loaded")
    }
}
