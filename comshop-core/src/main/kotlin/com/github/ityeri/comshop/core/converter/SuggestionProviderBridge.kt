package com.github.ityeri.comshop.core.converter

import com.github.ityeri.comshop.ir.node.ComshopSuggestionProvider
import com.mojang.brigadier.context.CommandContext
import com.mojang.brigadier.suggestion.SuggestionProvider
import com.mojang.brigadier.suggestion.Suggestions
import com.mojang.brigadier.suggestion.SuggestionsBuilder
import io.papermc.paper.command.brigadier.CommandSourceStack
import java.util.concurrent.CompletableFuture


class SuggestionProviderBridge(
    val comshopSuggestionProvider: ComshopSuggestionProvider
) : SuggestionProvider<CommandSourceStack> {
    override fun getSuggestions(
        context: CommandContext<CommandSourceStack?>?,
        builder: SuggestionsBuilder?
    ): CompletableFuture<Suggestions?>? {
        TODO("Not yet implemented")
    }
}
