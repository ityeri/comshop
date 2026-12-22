package com.github.ityeri.comshop.core.entry

import com.github.ityeri.comshop.ir.node.ComshopCommandNode
import com.github.ityeri.comshop.ir.node.StructureNode
import org.bukkit.plugin.java.JavaPlugin

interface AbstractCommandRegistrar {
    fun init(plugin: JavaPlugin)
    fun register(node: StructureNode<ComshopCommandNode>)
}
