class Solution {
    fun largestRectangleArea(heights: IntArray): Int {
        val stack = ArrayDeque<Pair<Int,Int>>()
        var maxArea = -1

        for(index in heights.indices) {
            val height = heights[index]
            if(stack.isEmpty() || stack.last().second <= height) {
                stack.addLast(Pair(index, height))
            } else {
                
                var popped = Pair(-1,-1)
                var right = index
                while(!stack.isEmpty() && stack.last().second > height) {
                    popped = stack.removeLast()
                    val mult = right - popped.first
                    maxArea = maxOf(popped.second * mult, maxArea)
                }
                stack.addLast(Pair(popped.first, height))
            }
        }
            
        var popped = Pair(-1,-1)
        val right = heights.size - 1
        while(!stack.isEmpty()) {
            popped = stack.removeLast()
            maxArea = maxOf(popped.second * (right - popped.first +1), maxArea)
        }

        return maxArea
    }
}
