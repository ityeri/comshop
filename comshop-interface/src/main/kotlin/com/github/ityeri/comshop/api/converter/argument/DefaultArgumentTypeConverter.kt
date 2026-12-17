package com.github.ityeri.comshop.api.converter.argument

import com.github.ityeri.comshop.api.argument.ComshopArgumentType
import com.github.ityeri.comshop.api.argument.ComshopCustomArgumentType
import com.github.ityeri.comshop.api.argument.NativeArgumentType
import com.mojang.brigadier.arguments.ArgumentType
import kotlin.reflect.KClass
import kotlin.reflect.safeCast


class DefaultArgumentTypeConverter<
    SupportedArgumentType : NativeArgumentType<*>,
    ConverterSupportedArgumentType : SupportedArgumentType
    >(
    val supportedNativeTypeBound: KClass<SupportedArgumentType>,
    val nativeTypeConverters: List<NativeArgumentTypeConverter<ConverterSupportedArgumentType>>
) : ArgumentTypeConverter {
    override fun <T : Any> toBrigadierType(comshopArgumentType: ComshopArgumentType<T>): ArgumentType<T> =
        when (comshopArgumentType) {
            is ComshopCustomArgumentType<T, *> -> {
                customToBrigadierType(comshopArgumentType)
            }

            is NativeArgumentType<*> -> {
                if (supportedNativeTypeBound.isInstance(comshopArgumentType)) {
                    @Suppress("UNCHECKED_CAST")
                    nativeToBrigadierType(comshopArgumentType as SupportedArgumentType)
                } else {
                    throw IllegalArgumentException(
                        "The passed NativeArgumentType `${comshopArgumentType}` " +
                            "is not a type supported by this converter"
                    )
                }
            }

            else -> {
                throw IllegalArgumentException("Unknown subtype of ComshopArgumentType has been passed")
            }
        }

    fun <T : Any, N : Any> customToBrigadierType(comshopCustomType: ComshopCustomArgumentType<T, N>): ArgumentType<T> =
        if (supportedNativeTypeBound.isInstance(comshopCustomType.nativeArgumentType)) {
            @Suppress("UNCHECKED_CAST")
            val brigadierArgumentType = nativeToBrigadierType<N>(
                comshopCustomType.nativeArgumentType as SupportedArgumentType
            )

            CustomArgumentTypeBridge(comshopCustomType, brigadierArgumentType)
        } else {
            throw IllegalArgumentException(
                "The native type of passed custom argument type " +
                    "`${comshopCustomType.nativeArgumentType}` is not a type supported by this converter"
            )
        }

    fun <T : Any> nativeToBrigadierType(comshopNativeType: SupportedArgumentType): ArgumentType<T> =
        nativeTypeConverters.fold(null) { convertedType, converter ->
            convertedType
                ?: if (converter.supportedNativeTypeBound.isInstance(comshopNativeType)) {
                    converter.nativeToBrigadierType(
                        converter.supportedNativeTypeBound.safeCast(converter)!!
                    )
                } else {
                    null
                }
        } ?: throw IllegalArgumentException(
            "No matched native type converter for `${comshopNativeType}`. " +
                "Did you missed some required NativeArgumentTypeConverter?"
        )
}
