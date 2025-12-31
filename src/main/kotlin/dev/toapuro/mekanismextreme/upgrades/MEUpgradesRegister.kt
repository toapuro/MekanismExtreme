package dev.toapuro.mekanismextreme.upgrades

import dev.lapis256.mekanism_empowered.core.common.upgrade.UpgradeInfoHandler
import dev.lapis256.mekanism_empowered.core.common.util.AdditionalUpgradeUtil
import dev.toapuro.mekanismextreme.upgrades.MEUpgrades.PARALLEL_UPGRADE
import mekanism.api.Upgrade
import mekanism.common.block.attribute.AttributeUpgradeSupport
import mekanism.common.content.blocktype.Machine
import mekanism.common.registries.MekanismBlockTypes
import mekanism.common.util.UpgradeUtils
import java.util.function.Predicate

object MEUpgradesRegister {
    fun register() {
        UpgradeInfoHandler.register(PARALLEL_UPGRADE.get(), UpgradeUtils::getExpScaledInfo)

        for (machine in gatherBlockTypes({ machine -> isRecipeMachine(machine) })) {
            AdditionalUpgradeUtil.addSupported(machine, PARALLEL_UPGRADE.get())
        }
    }

    fun isRecipeMachine(machine: Machine<*>): Boolean {
        val support = machine.get(AttributeUpgradeSupport::class.java)
        if(support == null) return false

        return support.supportedUpgrades.contains(Upgrade.SPEED)
    }

    fun gatherBlockTypes(filter: Predicate<Machine<*>>): List<Machine<*>> {
        return MekanismBlockTypes::class.java.declaredFields
            .filter { field -> field.canAccess(null) }
            .map { field -> field.get(null) }
            .filter { value -> value is Machine<*> }
            .map { value -> value as Machine<*> }
            .filter { machine -> filter.test(machine) }
    }
}
