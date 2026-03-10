package com.relapps.wordlehelper.presentation

import kotlinx.browser.document
import org.w3c.dom.HTMLButtonElement
import org.w3c.dom.HTMLElement
import org.w3c.dom.HTMLInputElement

class UIController(
    val onStateChanged: (ExtensionState) -> Unit
) {
    private val loadingOverlay = document.getElementById("loading-overlay") as? HTMLElement
    val allowedInput = document.getElementById("allowed-input") as? HTMLInputElement
    val blacklistedInput = document.getElementById("blacklisted-input") as? HTMLInputElement
    val dictionaryToggle = document.getElementById("dictionary-toggle") as? HTMLInputElement
    val solveBtn = document.getElementById("solve-btn") as? HTMLButtonElement
    val resultsDiv = document.getElementById("results")

    var state: ExtensionState = ExtensionState.Loading
        set(value) {
            field = value
            render(value)
        }

    fun setupListeners() {
        val updateState = {
            val currentState = ExtensionState.Ready(
                allowed = allowedInput?.value ?: "",
                blacklist = blacklistedInput?.value ?: ""
            )
            onStateChanged(currentState)
        }
        allowedInput?.oninput = {updateState()}
        blacklistedInput?.oninput = {updateState()}
    }

    fun render(state: ExtensionState) {
        dictionaryToggle?.style?.display = "none"
        when(state) {
            is ExtensionState.Error -> {
                loadingOverlay?.textContent = "Error: ${state.message}"
                loadingOverlay?.style?.color = "red"
            }
            ExtensionState.Loading -> {
                loadingOverlay?.style?.display = "flex"
                solveBtn?.disabled = true
                allowedInput?.disabled = true
                blacklistedInput?.disabled = true
            }
            is ExtensionState.Ready -> {
                console.log("Hiding overlay now...")
                loadingOverlay?.style?.display = "none"
                solveBtn?.disabled = false
                allowedInput?.disabled = false
                blacklistedInput?.disabled = false
            }
        }
    }
}