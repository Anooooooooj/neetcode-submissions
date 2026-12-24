/**
 * Definition of Interval:
 * class Interval(var start: Int, var end: Int) {}
 */

class Solution {
    fun canAttendMeetings(intervals: List<Interval>): Boolean {
        if(intervals.size == 0) return true
        if(intervals.size == 1) return true

        val sorted = intervals.sortedWith(compareBy<Interval>{it.start}.thenBy{it.end})

        var minStart = sorted[0].start
        var maxEnd = sorted[0].end
        
        for(i in 1 until sorted.size) {
            val int = sorted[i]

            if(int.start >= maxEnd) {
                minStart = int.start
                maxEnd = int.end
            } else {
                return false
            }
        }

        return true
    }
}
