package com.relapps.wordlehelper

import com.relapps.wordlehelper.domain.TrieNode
import com.relapps.wordlehelper.extensions.buildEnglishTrie
import com.relapps.wordlehelper.extensions.readTextFile
import com.relapps.wordlehelper.presentation.ExtensionState
import com.relapps.wordlehelper.presentation.UIController
import com.relapps.wordlehelper.tools.wordleSolver
import kotlinx.browser.document
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.yield
import org.w3c.dom.HTMLInputElement
import org.w3c.dom.HTMLButtonElement

fun main() {
    var currentState: ExtensionState = ExtensionState.Loading

    val ui = UIController { newState ->
        currentState = newState
        // If you had a render function, you'd call it here
    }
    val root = TrieNode()

    //ui.state = ExtensionState.Loading

    GlobalScope.launch {
        try {
//            fun getExtensionResource(path: String): String {
//                return js("chrome.runtime.getURL(path)") as String
//            }
//
//// In your main/launch block:
//            val internalPath = getExtensionResource("english_dictionary.txt")
//            val lines = readTextFile(internalPath)
            console.log("Starting fetch...")
            val lines = readTextFile("english_dictionary.txt")
            if (lines != null) {
                console.log("Dictionary loaded. Words: ${lines.size}")
                lines.forEachIndexed  { index, word ->
                    console.log("Inserting word $word into trie")
                    root.insert(word)

                    if (index % 500 == 0) {
                        yield()
                    }
                }
                // Trigger the UI change via state setter
                //ui.state = ExtensionState.Ready()
                ui.setupListeners() // Start watching keystrokes
                currentState = ExtensionState.Ready()
                ui.render(currentState)
            } else {
                ui.state = ExtensionState.Error("Dictionary file missing.")
            }
        } catch (e: Exception) {
            console.error("Corrupt Coroutine:", e)
            ui.state = ExtensionState.Error(e.message ?: "Unknown Error")
        }
    }

    // Solve logic remains decoupled
    (document.getElementById("solve-btn") as? HTMLButtonElement)?.onclick = {
        val state = currentState
        if (state is ExtensionState.Ready) {
            val resultsDiv = document.getElementById("results")
            val suggestions = wordleSolver(state.allowed, root, state.blacklist)
            console.log(suggestions.joinToString())
//

            resultsDiv?.textContent = if (suggestions.isEmpty()) {
                "No words found."
            } else {
                "Try: " + suggestions.joinToString(", ")
            }
        }
    }
//    val root = TrieNode().buildEnglishTrie()
//    // No DOMContentLoaded wrapper needed
//    val allowedInput = document.getElementById("allowed-input") as? HTMLInputElement
//    val blacklistedInput = document.getElementById("blacklisted-input") as? HTMLInputElement
//    val dictionaryToggle = document.getElementById("dictionary-toggle") as? HTMLInputElement
//    val solveBtn = document.getElementById("solve-btn") as? HTMLButtonElement

//
//    solveBtn?.onclick = { // Use onclick for simplicity in JS
//        val allowed = allowedInput?.value?.lowercase() ?: ""
//        val blacklisted = blacklistedInput?.value?.lowercase() ?: ""
//        val useExtended = dictionaryToggle?.checked ?: false
//
//        if (root.children.all { it == null }) {
//            resultsDiv?.textContent =  "dictionary trie is empty"
//        } else {
//            val suggestions = wordleSolver(allowed, root, blacklisted)
//
//
//            resultsDiv?.textContent = if (suggestions.isEmpty()) {
//                "No words found."
//            } else {
//                "Try: " + suggestions.joinToString(", ")
//            }
//        }
//
//
//    }
}
