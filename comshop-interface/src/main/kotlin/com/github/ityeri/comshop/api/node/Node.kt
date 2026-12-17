package com.github.ityeri.comshop.api.node

sealed class Node<out T> {
    class Single<T>(val value: T) : Node<T>()
    class Union<T>(val nodes: Iterable<Node<T>>) : Node<T>() {
        constructor(vararg nodes: Node<T>) : this(nodes.toList())
    }

    class Chain<T>(val nodes: List<Node<T>>) : Node<T>() {
        constructor(vararg nodes: Node<T>) : this(nodes.toList())
    }
}
