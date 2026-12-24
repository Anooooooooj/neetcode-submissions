class Solution {
    fun carFleet(target: Int, position: IntArray, speed: IntArray): Int {
        
        val stack = ArrayDeque<Pair<Int,Float>>()

        val zipped = position.zip(speed).sortedByDescending { it.first }

        for(i in 0 until zipped.size) {
            val pos = zipped[i].first
            val speed = zipped[i].second

            val current =  Pair(pos, (target - pos).toFloat()/speed.toFloat())

            
            var toAdd: Pair<Int,Float>? = null
            if(stack.isNotEmpty() && current.second <= stack.last().second) {
                toAdd = if(current.first >= stack.last().first) {
                    current
                } else {
                    stack.last()
                }
                stack.removeLast()
            }
            
            stack.addLast(toAdd ?: current)


        }

        return stack.size
    }
}
