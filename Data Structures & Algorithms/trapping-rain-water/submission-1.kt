class Solution {
    fun trap(height: IntArray): Int {
        val queue = ArrayDeque<Int>()
        var area = 0

        for(h in height) {
            if(queue.isEmpty()) {
                if(h > 0) queue.addLast(h)
            } else {
                if(h < queue.first()) {
                    queue.addLast(h)
                }
                else {
                    val min = minOf(queue.removeFirst(), h)
                    
                    while(!queue.isEmpty() && h >= min) {
                        area += min - queue.removeFirst()
                    }
                    queue.addLast(h)
                }
            }
        }

        val queue1 = ArrayDeque<Int>()
        while(!queue.isEmpty()) {
            val h = queue.removeLast()
            if(queue1.isEmpty()) {
                if(h > 0) queue1.addLast(h)
            } else {
                if(h < queue1.first()) {
                    queue1.addLast(h)
                }
                else {
                    val min = minOf(queue1.removeFirst(), h)
                    
                    while(!queue1.isEmpty() && h >= min) {
                        area += min - queue1.removeFirst()
                    }
                    queue1.addLast(h)
                }
            }
        }
        return area
    }
}
