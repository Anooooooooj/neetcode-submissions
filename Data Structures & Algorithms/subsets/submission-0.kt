class Solution {
    fun subsets(nums: IntArray): List<List<Int>> {
        val res = mutableListOf<List<Int>>()
        val subset = mutableListOf<Int>()

        fun sst(i: Int) {
            if(i >= nums.size) {
                res.add(subset.toList())
                return
            }

            subset.add(nums[i])
            sst(i + 1)
            subset.removeAt(subset.size - 1)
            sst(i + 1)
        }

        sst(0)

        return res

    }
}
