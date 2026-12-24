class MedianFinder {
    // first half
    val first = PriorityQueue<Int>(compareByDescending<Int>{it})

    // second half
    val second = PriorityQueue<Int>()

    fun addNum(num: Int) {
        // where shoould it go
        val queue = if(num < second.peek() ?: Int.MAX_VALUE) {
            first
        } else {
            second
        }

        queue.offer(num)

        // adjust the size to have a diff of max 1
        while(abs(first.size - second.size) > 1) {
            if(first.size > second.size) {
                second.offer(first.poll())
            } else {
                first.offer(second.poll())
            }
        }
    }

    fun findMedian(): Double {
        return if(first.size == second.size) {
            ((first.peek() + second.peek()).toDouble()/ 2.toDouble()).toDouble()
        } else {
            if(first.size > second.size) {
                first.peek().toDouble()
            } else {
                second.peek().toDouble()
            }
        }
    }
}
