package com.relapps.wordlehelper.presentation

sealed class ExtensionState {
    object Loading: ExtensionState()
    data class Ready(
        val allowed: String = "",
        val blacklist: String = ""
    ): ExtensionState()
    data class Error(val message: String): ExtensionState()
}