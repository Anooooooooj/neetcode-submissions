class Solution {
    fun lastStoneWeight(stones: IntArray): Int {
        val priQueue = PriorityQueue<Int>(compareByDescending{it})

        for(stone in stones) {
            priQueue.offer(stone)
        }

        while(priQueue.size > 1) {
            var high = priQueue.poll()
            var second = priQueue.poll()

            if(high > second) {
                priQueue.add(high - second)
            }
        }

        return if(priQueue.isEmpty()) 0 else priQueue.peek()
    }
}
