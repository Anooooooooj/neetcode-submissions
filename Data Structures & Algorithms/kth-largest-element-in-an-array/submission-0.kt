class Solution {
    fun findKthLargest(nums: IntArray, k: Int): Int {
        val pri = PriorityQueue<Int>()

        for(num in nums) {

            if(pri.size < k) {
                pri.offer(num)
            } else {
                val min = pri.peek()
                if(min < num) {
                    pri.poll()
                    pri.offer(num)
                }
            }
        }

        return pri.peek()
    }
}
