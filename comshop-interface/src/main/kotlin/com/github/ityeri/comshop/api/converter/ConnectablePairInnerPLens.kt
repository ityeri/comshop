package com.github.ityeri.comshop.api.converter

import arrow.optics.PLens
import com.github.ityeri.comshop.api.node.ComshopCommandBlock
import com.github.ityeri.comshop.api.node.ComshopCommandNode
import com.mojang.brigadier.Command
import io.papermc.paper.command.brigadier.CommandSourceStack

data class ConnectablePair(
    val headNode: ComshopCommandNode,
    val tail: BrigadierBuilderTail
)

// For ConnectablePair(s) which its headNode has a command,
// tail is treated as just useless information or non-exist field
// So under this assumption, this?? lens(or iso)? is lawful??
// probably
val connectablePairInnerPLens = PLens<
    ConnectablePair, BrigadierBuilderTail,
    Choice3<ComshopCommandNode.LiteralCommandNode, ComshopCommandNode.ArgumentNode<*>, ComshopCommandBlock>,
    Choice3<TaillessBrigadierNode.Literal, TaillessBrigadierNode.Argument, Command<CommandSourceStack>>
    >(
    get = { connectable ->
        when (connectable.headNode) {
            is ComshopCommandNode.LiteralCommandNode -> {
                Choice3.First(connectable.headNode)
            }

            is ComshopCommandNode.ArgumentNode<*> -> {
                Choice3.Second(connectable.headNode)
            }

            is ComshopCommandNode.ExecutionNode -> {
                Choice3.Third(connectable.headNode.commandBlock)
            }
        }
    },
    set = { connectable, converted ->
        when (converted) {
            is Choice3.First<TaillessBrigadierNode.Literal> -> {
                BrigadierBuilderTail(
                    BrigadierNodeBuilder(
                        innerNode = converted.value,
                        children = connectable.tail.entries
                    )
                )
            }

            is Choice3.Second<TaillessBrigadierNode.Argument> -> {
                BrigadierBuilderTail(
                    BrigadierNodeBuilder(
                        innerNode = converted.value,
                        children = connectable.tail.entries
                    )
                )
            }

            is Choice3.Third<Command<CommandSourceStack>> -> {
                BrigadierBuilderTail(pendingCommand = converted.value)
            }
        }
    }
)
