package com.github.ityeri.comshop.core.converter.argument

import com.github.ityeri.comshop.ir.argument.ComshopCustomArgumentType
import com.github.ityeri.comshop.ir.context.CommandWritingContext
import com.github.ityeri.comshop.ir.exception.ComshopCommandException
import com.mojang.brigadier.StringReader
import com.mojang.brigadier.arguments.ArgumentType
import com.mojang.brigadier.context.CommandContext
import com.mojang.brigadier.exceptions.CommandSyntaxException
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType
import com.mojang.brigadier.suggestion.SuggestionProvider
import com.mojang.brigadier.suggestion.Suggestions
import com.mojang.brigadier.suggestion.SuggestionsBuilder
import io.papermc.paper.command.brigadier.CommandSourceStack
import io.papermc.paper.command.brigadier.MessageComponentSerializer
import io.papermc.paper.command.brigadier.argument.CustomArgumentType
import java.util.concurrent.CompletableFuture

class CustomArgumentTypeBridge<T : Any, N : Any>(
    val comshopArgumentType: ComshopCustomArgumentType<T, N>,
    val brigadierNativeArgumentType: ArgumentType<N>
) : CustomArgumentType<T, N> {

    val suggestionProvider =
        SuggestionProvider<CommandSourceStack> { context, builder ->
            comshopArgumentType.suggest(
                CommandWritingContext(builder.input, builder.start),
                context.source as CommandSourceStack
            ).forEach { suggestionElement ->
                if (suggestionElement.tooltipMessage == null) {
                    builder.suggest(suggestionElement.text)
                } else {
                    builder.suggest(
                        suggestionElement.text,
                        suggestionElement.tooltipMessage?.let { it ->
                            MessageComponentSerializer.message()
                                .serialize(it)
                        }
                    )
                }
            }

            builder.buildFuture()
        }


    override fun parse(reader: StringReader): T {
        throw NotImplementedError(
            "The ComshopCustomArgumentType does not support parsing without a source value"
        )
    }

    override fun <S : Any> parse(reader: StringReader, source: S): T =
        when (source) {
            is CommandSourceStack -> {
                val convertedValue = nativeType.parse(reader, source)

                try {
                    comshopArgumentType.parse(convertedValue, source)
                } catch (e: ComshopCommandException) {
                    throw SimpleCommandExceptionType({ e.message }).create()
                } catch (e: CommandSyntaxException) {
                    throw IllegalStateException(
                        "Method ComshopCustomArgumentType.parse should not throw CommandSyntaxException, "
                            + "which belongs to brigadier. Use ComshopCommandException instead",
                        e
                    )
                }
            }

            else -> {
                throw NotImplementedError(
                    "The ComshopCustomArgumentType only support a CommandSourceStack as source value"
                )
            }
        }

    override fun <S : Any> listSuggestions(
        context: CommandContext<S>,
        builder: SuggestionsBuilder
    ): CompletableFuture<Suggestions> {
        if (context.source !is CommandSourceStack) {
            throw NotImplementedError(
                "The ComshopCustomArgumentType only support a CommandSourceStack as source value"
            )
        } else {
            @Suppress("UNCHECKED_CAST")
            return suggestionProvider.getSuggestions(context as CommandContext<CommandSourceStack>, builder)
        }
    }

    override fun getNativeType(): ArgumentType<N> = brigadierNativeArgumentType
}
