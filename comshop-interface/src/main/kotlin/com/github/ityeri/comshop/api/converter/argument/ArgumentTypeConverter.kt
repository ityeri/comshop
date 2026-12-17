package com.github.ityeri.comshop.api.converter.argument

import com.github.ityeri.comshop.api.argument.ComshopArgumentType
import com.mojang.brigadier.arguments.ArgumentType

interface ArgumentTypeConverter {
    fun <T : Any> toBrigadierType(comshopArgumentType: ComshopArgumentType<T>): ArgumentType<T>
}
