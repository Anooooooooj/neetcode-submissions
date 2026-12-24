class Solution {
    fun minEatingSpeed(piles: IntArray, h: Int): Int {
        var start = 1
        var end = piles.max()
        var mid = (start + end) / 2

        var min = end

        while(start <= end) {
            
            mid = (start)  + (end - start) / 2
            var total = 0L
            piles.forEach {
                total += ceil(it.toDouble()/mid).toLong()

            }
            
            if(total <= h) {
                min = mid
                end = mid - 1
            } else {
                start = mid + 1
            }
        }
        
        return min


    }
}
