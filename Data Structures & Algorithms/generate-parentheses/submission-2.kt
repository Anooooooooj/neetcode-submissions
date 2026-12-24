class Solution {
    fun generateParenthesis(n: Int): List<String> {
        val res = mutableSetOf<String>()
        data class State (
            val i: Int,
            val strList: List<String>,
        )

        val queue = mutableSetOf<State>()
        queue.add(State(1, listOf("()")))
        
        while(!queue.isEmpty()) {
            val state = queue.first().also { queue.remove(it) }

            if(state.i == n) {
                res.add(state.strList.joinToString(""))
                continue
            }


            val set = mutableSetOf<List<String>>()
            val list = state.strList
            for (l in list.indices) {
                val inner = StringBuilder()
                for (r in l until list.size) {
                    inner.append(list[r])
                    set.add(list.subList(0, l) + listOf("($inner)") + list.subList(r + 1, list.size))
                }
            }

            set.add(state.strList + listOf("()"))
        

            for(value in set) {
                queue.add(State(state.i + 1, value))
            }

        }

        return res.toList()
    }
}
