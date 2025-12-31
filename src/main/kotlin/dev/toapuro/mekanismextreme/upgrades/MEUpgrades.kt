package dev.toapuro.mekanismextreme.upgrades

import dev.lapis256.mekanism_empowered.core.api.upgrade.AdditionalUpgrade.register
import dev.lapis256.mekanism_empowered.core.api.upgrade.IAdditionalUpgrades
import dev.toapuro.mekanismextreme.lang.MELang
import mekanism.api.text.EnumColor

object MEUpgrades : IAdditionalUpgrades {

    @JvmStatic
    var PARALLEL_UPGRADE = register(
        "parallel", "Parallel Upgrade", MELang.UPGRADE_PARALLEL, MELang.UPGRADE_PARALLEL_DESCRIPTION, 8, EnumColor.AQUA
    )
}
