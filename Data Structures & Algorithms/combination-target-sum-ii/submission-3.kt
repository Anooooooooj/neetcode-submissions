class Solution {
    fun combinationSum2(candidates: IntArray, target: Int): List<List<Int>> {
         val res = mutableSetOf<Map<Int, Int>>()

        data class State (
            val i:Int,
            val sum: Int,
            val map: Map<Int, Int>
        )

        val queue = ArrayDeque<State>()
        candidates.sort()

        val total = candidates.sum()

        queue.addLast(State(0, 0, emptyMap<Int, Int>()))

        while(!queue.isEmpty()) {
            val state = queue.removeFirst()!!

            if(state.i == candidates.size) {
                break
            }

            val v = candidates[state.i]
            var j = state.i
            while (j < candidates.size && candidates[j] == v) j++

            queue.addLast(State(j, state.sum, state.map))          // take 0 copies

            for (k in 1..(j - state.i)) {
                val newSum = state.sum + k * v
                if (newSum > target) break                          // sorted ⇒ break, not continue
                val newMap = state.map + (v to k)
                if (newSum == target) {
                    res.add(newMap)
                } else {
                    queue.addLast(State(j, newSum, newMap))
                }
                
            }
            
        }

        
        
        return res.map {
            it.flatMap {(item, count) ->
                List(count) { item }
            }
        }

    }
}
