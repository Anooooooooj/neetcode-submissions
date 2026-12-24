class Solution {
    fun eraseOverlapIntervals(intervals: Array<IntArray>): Int {
        intervals.sortWith(compareByDescending<IntArray>{it[0]}.thenBy{it[1]})
    
        if(intervals.size == 1) return 0

        var oldI = intervals[0][0]
        var oldJ = intervals[0][1]

        var res = 0

        for (i in 1 until intervals.size) {
            val currI = intervals[i][0]
            val currJ = intervals[i][1]

            if(currJ > oldI) {
                //oldI = minOf(oldI, currI)
                //oldJ = maxOf(oldJ, currJ)
                res ++
            } else {
                oldI = currI
                oldJ = currJ
            }

        }

        return res
        
    }
}
