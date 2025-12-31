@file:Suppress("PropertyName")

package dev.toapuro.mekanismextreme.item

import dev.lapis256.mekanism_empowered.core.common.upgrade.UpgradeItemRegistry
import dev.toapuro.mekanismextreme.MekanismExtreme
import dev.toapuro.mekanismextreme.upgrades.MEUpgrades
import mekanism.api.Upgrade
import mekanism.common.item.ItemUpgrade
import mekanism.common.registration.impl.ItemDeferredRegister
import mekanism.common.registration.impl.ItemRegistryObject
import net.minecraft.world.item.Item

object MEItems {

    val ITEMS = ItemDeferredRegister(MekanismExtreme.MODID)
    val UPGRADE_PARALLEL = registerUpgrade(MEUpgrades.PARALLEL_UPGRADE.get())

    init {
        UpgradeItemRegistry.register(MEUpgrades.PARALLEL_UPGRADE, UPGRADE_PARALLEL)
    }

    private fun registerUpgrade(upgrade: Upgrade): ItemRegistryObject<ItemUpgrade> =
        registerItem("upgrade_${upgrade.name}") {
            ItemUpgrade(upgrade, Item.Properties())
        }

    private fun <ITEM : Item> registerItem(path: String, supplier: (Item.Properties) -> ITEM): ItemRegistryObject<ITEM> =
        ITEMS.register(path, supplier)
}
