class Solution {
    fun letterCombinations(digits: String): List<String> {
            val map = mapOf(
                "2" to listOf("a", "b", "c"),
                "3" to listOf("d", "e", "f"),
                "4" to listOf("g", "h", "i"),
                "5" to listOf("j", "k", "l"),
                "6" to listOf("m", "n", "o"),
                "7" to listOf("p","q","r","s"),
                "8" to listOf("t","u","v"),
                "9" to listOf("w","x","y","z")
            )

            if(digits.isEmpty()) return emptyList()
            
            val res = mutableListOf<String>()
            data class State (
                val i: Int,
                val list: List<String>
            )
            val queue = ArrayDeque<State>()
            queue.addLast(State(0, emptyList()))

            while(!queue.isEmpty()) {
                val state = queue.removeLast()!!

                if(state.i == digits.length) {
                    res.add(state.list.joinToString(""))
                    continue
                }

                val digit = digits[state.i].toString() ?: break

                val listOfStrings = map[digit] ?: emptyList()
                for(value in listOfStrings) {
                    queue.add(State(state.i + 1, state.list + listOf(value)))
                }
            }

            return res

    }
}
