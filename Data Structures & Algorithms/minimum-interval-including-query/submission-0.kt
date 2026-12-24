class Solution {
    fun minInterval(intervals: Array<IntArray>, queries: IntArray): IntArray {
          
        data class Event(val time: Int, val type: Int, val sizeOrQueryIndex: Int, val idx: Int)
        val events = mutableListOf<Event>()

        // Create events for intervals
        for ((idx, interval) in intervals.withIndex()) {
            val (start, end) = interval
            val size = end - start + 1
            events.add(Event(start, 0, size, idx))
            events.add(Event(end, 2, size, idx))
        }

        // Create events for queries
        for ((i, q) in queries.withIndex()) {
            events.add(Event(q, 1, i, -1))
        }

        // Sort events by time and type
        events.sortWith(compareBy({ it.time }, { it.type }))

        val sizes = PriorityQueue<Pair<Int, Int>>(compareBy { it.first })
        val ans = IntArray(queries.size) { -1 }
        val inactive = BooleanArray(intervals.size)

        for (event in events) {
            when (event.type) {
                0 -> { // Interval start
                    sizes.add(Pair(event.sizeOrQueryIndex, event.idx))
                }
                2 -> { // Interval end
                    inactive[event.idx] = true
                }
                1 -> { // Query
                    val queryIdx = event.sizeOrQueryIndex
                    while (sizes.isNotEmpty() && inactive[sizes.peek().second]) {
                        sizes.poll()
                    }
                    if (sizes.isNotEmpty()) {
                        ans[queryIdx] = sizes.peek().first
                    }
                }
            }
        }

        return ans
    }
}
