class Solution {
    fun partition(s: String): List<List<String>> {
        val res = mutableListOf<List<String>>()
        data class State(
            val rem: String,
            val path: List<String>,
        )

        val queue = ArrayDeque<State>()
        queue.addLast(State(s, emptyList()))
        while(!queue.isEmpty()) {
            val state = queue.removeFirst()!!
            
            if(state.rem.isEmpty()) {
                res.add(state.path)
                continue
            }

            val str = StringBuilder()
            for(i in state.rem.indices) {
                str.append(state.rem[i])
                if(str.toString() == str.toString().reversed()) {
                    val newRem = state.rem.removeRange(0..i)

                    queue.add(State(newRem, state.path + listOf(str.toString())))
                }
            }
        }

       

        return res
    }
}
