package com.github.ityeri.comshop.core.converter

import com.github.ityeri.comshop.ir.context.ComshopContext
import com.github.ityeri.comshop.ir.exception.ComshopCommandException
import com.github.ityeri.comshop.ir.node.ComshopCommandBlock
import com.mojang.brigadier.Command
import com.mojang.brigadier.context.CommandContext
import com.mojang.brigadier.exceptions.CommandSyntaxException
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType
import io.papermc.paper.command.brigadier.CommandSourceStack

class CommandExecutionBlockBridge(val block: ComshopCommandBlock) : Command<CommandSourceStack> {
    override fun run(context: CommandContext<CommandSourceStack>): Int {
        val comshopContext = object : ComshopContext {
            override val source = context.source

            override fun <T> getArgument(name: String, clazz: Class<T>): T {
                return context.getArgument(name, clazz)
            }
        }

        return try {
            block.invoke(comshopContext).toInt()
        } catch (e: ComshopCommandException) {
            throw SimpleCommandExceptionType({ e.message }).create()
        } catch (e: CommandSyntaxException) {
            throw IllegalStateException(
                "Command execution block defined in comshop should not throw CommandSyntaxException, "
                    + "which belongs to brigadier. Use ComshopCommandException instead",
                e
            )
        }
    }
}
