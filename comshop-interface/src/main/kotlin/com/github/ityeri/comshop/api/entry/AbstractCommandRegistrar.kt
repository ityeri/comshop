package com.github.ityeri.comshop.api.entry

import com.github.ityeri.comshop.api.node.ComshopCommandNode
import com.github.ityeri.comshop.api.node.StructureNode
import org.bukkit.plugin.java.JavaPlugin

interface AbstractCommandRegistrar {
    fun init(plugin: JavaPlugin)
    fun register(node: StructureNode<ComshopCommandNode>)
}
