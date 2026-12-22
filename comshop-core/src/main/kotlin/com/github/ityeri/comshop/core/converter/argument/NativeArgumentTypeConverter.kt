package com.github.ityeri.comshop.core.converter.argument

import com.github.ityeri.comshop.ir.argument.NativeArgumentType
import com.mojang.brigadier.arguments.ArgumentType
import kotlin.reflect.KClass

interface NativeArgumentTypeConverter<NAT : NativeArgumentType<*>> {
    val supportedNativeTypeBound: KClass<NAT>
    fun <T : Any> nativeToBrigadierType(comshopType: NAT): ArgumentType<T>
}
