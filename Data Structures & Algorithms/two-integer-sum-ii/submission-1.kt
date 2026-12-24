class Solution {
    fun twoSum(numbers: IntArray, target: Int): IntArray {
        var left = 0
        var right = numbers.size - 1

        while (left < right) {
            val eLeft = numbers[left]
            val eRight = numbers[right]

            if((eLeft + eRight) > target) {
                right -= 1
            } else if ((eLeft + eRight) == target) {
                break
            } else {
               left += 1
            }
        }

        return intArrayOf(left + 1, right + 1)
    }
}
