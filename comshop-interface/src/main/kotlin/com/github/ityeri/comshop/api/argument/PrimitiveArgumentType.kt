package com.github.ityeri.comshop.api.argument


sealed interface PrimitiveArgumentType<T : Any> : NativeArgumentType<T> {
    // Primitive types
    // Primitive type class's name prefix follows the form: kotlin-side type name + Type suffix
    // ex: Int -> class IntType
    class BooleanType : PrimitiveArgumentType<Boolean>

    class IntType(
        val min: Int = Int.MIN_VALUE,
        val max: Int = Int.MAX_VALUE
    ) : PrimitiveArgumentType<Int>

    class FloatType(
        val min: Float = Float.MIN_VALUE,
        val max: Float = Float.MAX_VALUE
    ) : PrimitiveArgumentType<Float>

    class DoubleType(
        val min: Double = Double.MIN_VALUE,
        val max: Double = Double.MAX_VALUE
    ) : PrimitiveArgumentType<Double>

    class LongType(
        val min: Long = Long.MIN_VALUE,
        val max: Long = Long.MAX_VALUE
    ) : PrimitiveArgumentType<Long>

    class StringArgType( // Exceptional name to prevent conflict with `enum StringType`
        val stringType: StringType = StringType.WORD
    ) : PrimitiveArgumentType<String>
}
