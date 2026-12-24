class Solution {
    fun maxArea(heights: IntArray): Int {
        var left = 0
        var right = heights.size - 1

        var maxHeight = 0

        while(left < right) {
            val hLeft = heights[left]
            val hRight = heights[right] 
            val min = minOf(hLeft, hRight)

            maxHeight = maxOf((right - left) * min, maxHeight)

            if(hRight > hLeft) {
                left += 1
            } else {
                right -= 1
            }
        }
        return maxHeight
    }
}
