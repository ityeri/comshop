package com.github.ityeri.comshop.ir.node

import com.github.ityeri.comshop.ir.argument.ComshopArgumentType
import com.github.ityeri.comshop.ir.argument.SuggestionElement
import com.github.ityeri.comshop.ir.context.CommandResult
import com.github.ityeri.comshop.ir.context.CommandWritingContext
import com.github.ityeri.comshop.ir.context.ComshopContext
import io.papermc.paper.command.brigadier.CommandSourceStack


typealias ComshopSuggestionProvider = (CommandWritingContext, CommandSourceStack) -> Iterable<SuggestionElement>
typealias ComshopCommandBlock = (ComshopContext) -> CommandResult

sealed class ComshopCommandNode {
    class Literal(
        val name: String,
        val requiresChecker: (CommandSourceStack) -> Boolean = { true },
    ) : ComshopCommandNode()

    class Argument<T : Any>(
        val name: String,
        val argumentType: ComshopArgumentType<T>,
        val requiresChecker: (CommandSourceStack) -> Boolean = { _ -> true },
        val customSuggestionProvider: ComshopSuggestionProvider? = null
    ) : ComshopCommandNode()

    class Execution(
        val commandBlock: ComshopCommandBlock
    ) : ComshopCommandNode()
}
