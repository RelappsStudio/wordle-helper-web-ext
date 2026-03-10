package com.relapps.wordlehelper.domain

import kotlinx.serialization.Serializable

@Serializable
class TrieNode (
    var isEndOfWord: Boolean = false,
    val children: Array<TrieNode?> = arrayOfNulls<TrieNode>(26)

) {
    fun insert(word: String) {
        var currentNode = this
        for (char in word.lowercase()) {
            val index = char - 'a'
            if (index !in 0..25) continue
            if (currentNode.children[index] == null) {
                currentNode.children[index] = TrieNode()
            }
            currentNode =  currentNode.children[index]!!
        }
        currentNode.isEndOfWord = true
    }
}