class Solution {
    fun ladderLength(beginWord: String, endWord: String, wordList: MutableList<String>): Int {
        if(endWord !in wordList) return 0

        val patternMap = mutableMapOf<String, Set<String>>()
        wordList.add(beginWord)
        val newWordList = wordList.toSet()
        for(word in newWordList) {
            val list = word.mapIndexed<String> { index, char -> 
                val new = word.toCharArray()
                new[index] = '*'
                new.concatToString()
            }.toSet()
            patternMap[word] = list
        }

        val adjMap = mutableMapOf<String, List<String>>()

        for(key in patternMap.keys) {
            adjMap[key] = emptyList()
            for(word in newWordList) {
                if(key == word) continue
                val pattern = patternMap[key]!!
                val otherPattern = patternMap[word]!!

                if((pattern intersect otherPattern).size > 0) {
                    adjMap[key] = (adjMap[key] ?: emptyList()) + listOf(word) 
                }
            }
        }

        var result = Int.MAX_VALUE
        var visited = mutableSetOf<String>()
        data class State(
            val word: String, val previous: String, val length: Int
        )
        val queue = ArrayDeque<State>()
        queue.add(State(beginWord, beginWord, 1))
        while(!queue.isEmpty()) {
            val state = queue.removeFirst()!!
            val word = state.word
            val previous = state.previous
            val length = state.length

            if(word == endWord) {
                result = minOf(length, result)
                continue
            }

            if(word in visited) continue

            visited.add(word)
            val set = adjMap[word] ?: emptyList()

            for(nei in set) {
                if(nei == previous) continue
                queue.addLast((State(nei, word, length + 1)))
            } 
        }

        return if(result == Int.MAX_VALUE) 0 else result
    }
}
