class Solution {
    fun insert(intervals: Array<IntArray>, newInterval: IntArray): Array<IntArray> {
            if(intervals.size == 0) return arrayOf(newInterval)

            val res = mutableListOf<IntArray>()
            var newI = newInterval[0]
            var newJ = newInterval[1]
            var consumed = false

            for (i in 0 until intervals.size) {
                
                var currI = intervals[i][0]
                var currJ = intervals[i][1]

                if(newJ < currI) {
                    res.add(intArrayOf(newI, newJ))
                    newI = currI
                    newJ = currJ
                } else if(newI > currJ) {
                    res.add(intArrayOf(currI, currJ))
                } else {
                    newI = minOf(newI, currI)
                    newJ = maxOf(newJ, currJ)
                }

            }

    
            res.add(intArrayOf(newI, newJ))

            return res.toTypedArray()
            
    }
}
