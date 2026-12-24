class Solution {
    fun merge(intervals: Array<IntArray>): Array<IntArray> {
        intervals.sortWith ( compareBy<IntArray> { it[0] }.thenBy { it[1] })

        if(intervals.size == 1) return intervals

        var oldI = intervals[0][0]
        var oldJ = intervals[0][1]

        var res = mutableListOf<IntArray>()

        for (i in 1 until intervals.size) {
            val currI = intervals[i][0]
            val currJ = intervals[i][1]

            if(!(currI > oldJ)) {
                oldI = minOf(oldI, currI)
                oldJ = maxOf(oldJ, currJ) 
            } else {
                res.add(intArrayOf(oldI, oldJ))
                oldI = currI
                oldJ = currJ
            }

        }

        res.add(intArrayOf(oldI, oldJ))
        return res.toTypedArray()
    }
}
