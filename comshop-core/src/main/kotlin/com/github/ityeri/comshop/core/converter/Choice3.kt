package com.github.ityeri.comshop.core.converter


sealed class Choice3<out A, out B, out C> {
    data class First<out A>(val value: A) : Choice3<A, Nothing, Nothing>()
    data class Second<out B>(val value: B) : Choice3<Nothing, B, Nothing>()
    data class Third<out C>(val value: C) : Choice3<Nothing, Nothing, C>()

    inline fun <R> fold(
        ifFirst: (A) -> R,
        ifSecond: (B) -> R,
        ifThird: (C) -> R
    ): R = when (this) {
        is First -> ifFirst(value)
        is Second -> ifSecond(value)
        is Third -> ifThird(value)
    }
}

fun <S1, S2, S3, T1, T2, T3> split3(
    f1: (S1) -> T1,
    f2: (S2) -> T2,
    f3: (S3) -> T3,
): (Choice3<S1, S2, S3>) -> Choice3<T1, T2, T3> = { c ->
    c.fold(
        ifFirst = { Choice3.First(f1(it)) },
        ifSecond = { Choice3.Second(f2(it)) },
        ifThird = { Choice3.Third(f3(it)) },
    )
}
