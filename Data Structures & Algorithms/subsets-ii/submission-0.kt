class Solution {
    fun subsetsWithDup(nums: IntArray): List<List<Int>> {
        val res = mutableListOf<List<Int>>()
        nums.sort()

        data class State(
            val i: Int,
            val result: List<Int>
        )
        val queue = ArrayDeque<State>()

        queue.add(State(0, emptyList()))

        while(!queue.isEmpty()) {
            val state = queue.removeFirst()!!

            if(state.i == nums.size) {
                res.add(state.result)
                continue
            }

            var j = state.i
            var newList = state.result
            while(j < nums.size && nums[state.i] == nums[j]) {
                j++
            }

            println(j)

            var k = state.i

            while(k < nums.size && nums[state.i] == nums[k]) {
                val tempList = newList + listOf(nums[k])
                val newState = State(j, tempList)
                queue.add(newState)
                newList = tempList
                k++
            }

            queue.add(State(j, state.result))

        }

        return res
    }
}
