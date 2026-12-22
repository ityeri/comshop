package com.github.ityeri.comshop.core.converter.argument

import com.github.ityeri.comshop.ir.argument.ComshopArgumentType
import com.mojang.brigadier.arguments.ArgumentType

interface ArgumentTypeConverter {
    fun <T : Any> toBrigadierType(comshopArgumentType: ComshopArgumentType<T>): ArgumentType<T>
}
