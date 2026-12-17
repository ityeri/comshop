package com.github.ityeri.comshop.api.converter.argument

import com.github.ityeri.comshop.api.argument.PrimitiveArgumentType
import com.github.ityeri.comshop.api.argument.StringType
import com.mojang.brigadier.arguments.*

class PrimitiveArgumentTypeConverter(
) : NativeArgumentTypeConverter<PrimitiveArgumentType<*>> {
    override val supportedNativeTypeBound = PrimitiveArgumentType::class

    @Suppress("UNCHECKED_CAST")
    override fun <T : Any> nativeToBrigadierType(comshopType: PrimitiveArgumentType<*>): ArgumentType<T> =
        when (comshopType) {
            is PrimitiveArgumentType.BooleanType -> BoolArgumentType.bool()
            is PrimitiveArgumentType.DoubleType -> DoubleArgumentType.doubleArg(comshopType.min, comshopType.max)
            is PrimitiveArgumentType.FloatType -> FloatArgumentType.floatArg(comshopType.min, comshopType.max)
            is PrimitiveArgumentType.IntType -> IntegerArgumentType.integer(comshopType.min, comshopType.max)
            is PrimitiveArgumentType.LongType -> LongArgumentType.longArg(comshopType.min, comshopType.max)
            is PrimitiveArgumentType.StringArgType -> when (comshopType.stringType) {
                StringType.WORD -> StringArgumentType.word()
                StringType.QUOTED -> StringArgumentType.word()
                StringType.GREEDY -> StringArgumentType.word()
            }
        } as ArgumentType<T> // Unchecked runtime cast here
}
