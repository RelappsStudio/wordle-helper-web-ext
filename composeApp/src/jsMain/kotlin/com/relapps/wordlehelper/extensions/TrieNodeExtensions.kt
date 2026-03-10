package com.relapps.wordlehelper.extensions

import com.relapps.wordlehelper.domain.TrieNode
import com.relapps.wordlehelper.tools.readTextFile
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch


@OptIn(DelicateCoroutinesApi::class)
fun TrieNode.buildEnglishTrie(): TrieNode {
    val root = TrieNode()

    try {
        GlobalScope.launch {

            console.log("Starting fetch...")
            val lines = readTextFile("english_dictionary.txt")
            if (lines != null) {
                console.log("Dictionary loaded. Words: ${lines.size}")
                lines.forEach  { word ->
                    root.insert(word)
                }
            } else {
                throw Exception("Dictionary is empty")
            }
        }
    } catch  (e: Exception) {
        console.error("Corrupt Coroutine:", e)
        throw Exception("Corrupt coroutine")
    }




    return root
}

