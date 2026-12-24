class Solution {
    fun maxSlidingWindow(nums: IntArray, k: Int): IntArray {
        val treeMap = TreeMap<Int, Int>()

        var start = 0
        var end = 0

    
        val result = mutableListOf<Int>()
        if(k == 1 ) return nums
        if(k == nums.size) return IntArray(1) { nums.max() }

        while (end < nums.size) {
            val e = nums[end]
            treeMap[e] = (treeMap[e]?: 0) + 1

            if(end - start + 1 == k) {
                val s = nums[start]
                result.add(treeMap.lastKey())
                start += 1
                treeMap[s] = (treeMap[s]?: 0) - 1
                if(treeMap[s] == 0) treeMap.remove(s)
            }


            end += 1
        }

        return result.toIntArray()
    }
}
