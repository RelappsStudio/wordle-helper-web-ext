package com.relapps.wordlehelper.tools

import com.relapps.wordlehelper.domain.TrieNode
import kotlin.js.get

fun wordleSolver(s: String, root: TrieNode, blackList: String): List<String> {
    val result = mutableSetOf<String>()
    val chars = s.toCharArray().sortedArray()
    val blackListChars = blackList.toSet()
    val used = BooleanArray(chars.size)

    fun permuteWordle(currentNode: TrieNode, currentWord: StringBuilder) {

        if (currentNode.isEndOfWord && currentWord.length == chars.size) {
            result.add(currentWord.toString())
            return
        }

        for( i in chars.indices) {
            if (used[i] || (i > 0 && chars[i] == chars[i-1] && !used[i-1])) continue //

            val char = chars[i]

            //if currently processed character is a special one try combinations of all possible children
            if (char == '*' || char == '_') {
                used[i] = true
                for (alphabetIndex in 0..25) {
                    val nextNode = currentNode.children[alphabetIndex]
                    if (nextNode != null) {

                        val currentlyTriedChar = ('a' + alphabetIndex)
                        if (blackListChars.contains(currentlyTriedChar)) continue

                        currentWord.append(currentlyTriedChar)

                        permuteWordle(nextNode, currentWord)

                        //Clean up for backtracking
                        currentWord.deleteAt(currentWord.length - 1)

                    }
                }
                used[i] = false
            }
            //else process singular next node with standard dfs with backtracking
            //eg: get value, validate value, start recursion on value, then clean up all modifications made on or with value
            else {
                val nextNode = currentNode.children[char - 'a']

                if (nextNode != null) {
                    used[i] = true
                    currentWord.append(char)
                    permuteWordle(nextNode, currentWord)
                    currentWord.deleteAt(currentWord.length - 1)
                    used[i] = false

                }
            }

        }
    }

    permuteWordle(root, StringBuilder())
    return result.toList()
}