package com.github.ityeri.comshop.api.node

sealed class StructureNode<out T> {
    class Single<T>(val value: T) : StructureNode<T>()
    class Union<T>(val nodes: Iterable<StructureNode<T>>) : StructureNode<T>() {
        constructor(vararg nodes: StructureNode<T>) : this(nodes.toList())
    }

    class Chain<T>(val nodes: List<StructureNode<T>>) : StructureNode<T>() {
        constructor(vararg nodes: StructureNode<T>) : this(nodes.toList())
    }
}
