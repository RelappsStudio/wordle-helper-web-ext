package com.relapps.wordlehelper.extensions

import com.relapps.wordlehelper.domain.TrieNode
import kotlinx.browser.window
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.await
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json


fun TrieNode.buildEnglishTrie(): TrieNode {
    var root = TrieNode()

    GlobalScope.launch {

        val lines = readTextFile("/english_dictionary.txt")
        lines?.asSequence()?.forEach { word ->
            root.insert(word)
        }
    }


    return root
}

suspend fun readTextFile(path: String): List<String>? {
    return try {
        val response = window.fetch(path).await()
        if (!response.ok) throw Exception("HTTP error! status: ${response.status}")

        val text = response.text().await()
        text.split("\n").map { it.trim() }.filter { it.isNotEmpty() }
    } catch (e: Throwable) {
        // This is where "Operation aborted" is caught
        console.error("Fetch failed:", e)
        null
    }
}