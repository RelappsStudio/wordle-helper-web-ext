package com.relapps.wordlehelper.tools

import kotlinx.browser.window
import kotlinx.coroutines.await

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