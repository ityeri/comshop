package com.github.ityeri.comshop.api.converter

import com.github.ityeri.comshop.api.node.ComshopCommandBlock
import com.github.ityeri.comshop.api.node.ComshopCommandNode
import com.mojang.brigadier.Command
import io.papermc.paper.command.brigadier.CommandSourceStack

class TailConnector(
    val versionBridge: VersionBridge
) {
    val splitter = split3<
        ComshopCommandNode.LiteralCommandNode, ComshopCommandNode.ArgumentNode<*>, ComshopCommandBlock,
        TaillessBrigadierNode.Literal, TaillessBrigadierNode.Argument, Command<CommandSourceStack>
        >(
        // LiteralCommandNode
        f1 = { literalCommandNode ->
            TaillessBrigadierNode.Literal(
                literal = literalCommandNode.name,
                requiresChecker = literalCommandNode.requiresChecker
            )
        },
        // ArgumentNode
        f2 = { argumentNode ->
            TaillessBrigadierNode.Argument(
                name = argumentNode.name,
                argumentType = versionBridge.argumentTypeConverter.toBrigadierType(argumentNode.argumentType),
                customSuggestions = argumentNode.customSuggestionProvider?.let {
                    SuggestionProviderBridge(it)
                },
                requiresChecker = argumentNode.requiresChecker
            )
        },
        // Command
        f3 = { commandBlock -> CommandExecutionBlockBridge(commandBlock) }
    )

    fun toBrigadierBuilderTail(connectablePair: ConnectablePair): BrigadierBuilderTail =
        connectablePairInnerPLens.set(
            connectablePair,
            splitter.invoke(connectablePairInnerPLens.get(connectablePair))
        )
}