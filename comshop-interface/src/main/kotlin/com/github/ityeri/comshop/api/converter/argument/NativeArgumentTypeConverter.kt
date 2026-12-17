package com.github.ityeri.comshop.api.converter.argument

import com.github.ityeri.comshop.api.argument.NativeArgumentType
import com.mojang.brigadier.arguments.ArgumentType
import kotlin.reflect.KClass

interface NativeArgumentTypeConverter<NAT : NativeArgumentType<*>> {
    val supportedNativeTypeBound: KClass<NAT>
    fun <T : Any> nativeToBrigadierType(comshopType: NAT): ArgumentType<T>
}
