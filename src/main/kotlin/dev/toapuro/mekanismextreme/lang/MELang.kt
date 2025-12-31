package dev.toapuro.mekanismextreme.lang

import dev.toapuro.mekanismextreme.MekanismExtreme
import mekanism.api.text.ILangEntry
import net.minecraft.Util

enum class MELang(private val key: String) : ILangEntry {
    UPGRADE_PARALLEL("upgrade", "parallel"),
    UPGRADE_PARALLEL_DESCRIPTION("upgrade", "parallel.desc");

    constructor(type: String, path: String) : this(Util.makeDescriptionId(type, MekanismExtreme.id(path)))

    override fun getTranslationKey(): String {
        return this.key
    }
}
