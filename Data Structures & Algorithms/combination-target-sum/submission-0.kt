class Solution {
    fun combinationSum(nums: IntArray, target: Int): List<List<Int>> {
         val res = mutableListOf<List<Int>>()

        data class State (
            val i:Int,
            val sum: Int,
            val list: List<Int>
        )

        val queue = ArrayDeque<State>()

        val total = nums.sum()

        queue.addLast(State(0, 0, emptyList<Int>()))

        while(!queue.isEmpty()) {
            val state = queue.removeFirst()!!

            if(state.sum == target) {
                res.add(state.list)
                continue
            }

            if(state.sum > target || state.i == nums.size) {
                continue
            }

            val times = target / nums[state.i]

            //case for the same values unlimited times
            for(value in 1..times) {
                var newList = state.list
                var newSum = state.sum
    

                repeat(value) {
                    newList += listOf(nums[state.i])
                }
                newSum += nums[state.i] * value

                if(newSum <=  target) {
                    queue.addLast( 
                        State(state.i + 1, newSum, newList)
                    )
                }
                
            }

            queue.addLast( 
                State(state.i + 1, state.sum, state.list)
            )
            
        }

        return res.toList()

    }
}
