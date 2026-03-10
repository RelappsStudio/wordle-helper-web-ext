package com.relapps.wordlehelper

import com.relapps.wordlehelper.domain.TrieNode
import com.relapps.wordlehelper.extensions.buildEnglishTrie

import com.relapps.wordlehelper.presentation.ExtensionState
import com.relapps.wordlehelper.presentation.UIController
import com.relapps.wordlehelper.tools.wordleSolver
import kotlinx.browser.document
import kotlinx.coroutines.DelicateCoroutinesApi
import org.w3c.dom.HTMLButtonElement

@OptIn(DelicateCoroutinesApi::class)
fun main() {
    var currentState: ExtensionState = ExtensionState.Loading

    val ui = UIController { newState ->
        currentState = newState
    }

    var root = TrieNode()


    try {
        root = root.buildEnglishTrie()
        ui.setupListeners() // Start watching keystrokes
        currentState = ExtensionState.Ready()
        ui.render(currentState)
    } catch (e: Exception) {
            ui.state = ExtensionState.Error(e.message ?: "Unknown Error")
        }

    // Solve logic remains decoupled
    (document.getElementById("solve-btn") as? HTMLButtonElement)?.onclick = {
        val state = currentState
        if (state is ExtensionState.Ready) {
            val resultsDiv = document.getElementById("results")
            val suggestions = wordleSolver(state.allowed, root, state.blacklist)
            console.log(suggestions.joinToString())

            resultsDiv?.textContent = if (suggestions.isEmpty()) {
                "No words found."
            } else {
                "Try: " + suggestions.joinToString(", ")
            }
        }
    }

}
