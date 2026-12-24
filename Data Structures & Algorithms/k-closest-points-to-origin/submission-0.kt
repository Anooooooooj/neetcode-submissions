class Solution {
    fun kClosest(points: Array<IntArray>, k: Int): Array<IntArray> {
        data class Info(
            val distance: Double,
            val points: IntArray
        )
        val priQueue = PriorityQueue<Info>(compareByDescending<Info>{it.distance})
        
       

        for(point in points) {
            val x = point[0].toDouble()
            val y = point[1].toDouble()

            val distance = sqrt(x.pow(2) + y.pow(2))
            
            val info = Info(distance, intArrayOf(point[0], point[1]))

            if(priQueue.size < k) {
                priQueue.offer(info)
            } else {
                val max = priQueue.peek()
                if(max.distance > distance) {
                    priQueue.poll()
                    priQueue.offer(info)
                }
            }
        }

        return priQueue.map {it.points}.toTypedArray()
    }
}
