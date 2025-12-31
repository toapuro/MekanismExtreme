package dev.toapuro.mekanismextreme

import dev.toapuro.mekanismextreme.item.MEItems
import dev.toapuro.mekanismextreme.upgrades.MEUpgradesRegister
import net.minecraft.resources.ResourceLocation
import net.minecraftforge.fml.common.Mod
import thedarkcolour.kotlinforforge.forge.MOD_BUS

@Mod(MekanismExtreme.MODID)
object MekanismExtreme {

    const val MODID: String = "mekanismextreme"

    init {
        MEItems.ITEMS.register(MOD_BUS)
        MEUpgradesRegister.register()
    }

    @Suppress("DEPRECATION", "removal")
    fun id(path: String): ResourceLocation {
        return ResourceLocation(MODID, path)
    }
}
