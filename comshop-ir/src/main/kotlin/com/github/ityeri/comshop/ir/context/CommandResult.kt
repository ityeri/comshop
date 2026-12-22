package com.github.ityeri.comshop.ir.context

enum class CommandResult {
    SUCCESS,
    FAILED
    ;

    fun toInt(): Int =
        if (this == SUCCESS) 1
        else 0
}
