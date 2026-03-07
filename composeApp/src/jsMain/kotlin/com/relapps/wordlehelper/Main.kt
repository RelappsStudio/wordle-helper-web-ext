package com.relapps.wordlehelper

import kotlinx.browser.document
import org.w3c.dom.HTMLInputElement

fun main() {
    // This runs when the popup opens or the content script injects
    println("Wordle Helper Initialized")

    val input = document.getElementById("guess-input") as? HTMLInputElement
    val solveBtn = document.getElementById("solve-btn")

    solveBtn?.addEventListener("click", {
        val currentGuess = input?.value ?: ""
        val suggestions = solveWordle(currentGuess)
        document.getElementById("results")?.textContent = suggestions.joinToString(", ")
    })
}

fun solveWordle(input: String): List<String> {
    // Your ported logic goes here
    val dictionary = listOf("APPLE", "CRANE", "SLATE")
    return dictionary.filter { it.startsWith(input.uppercase()) }
}