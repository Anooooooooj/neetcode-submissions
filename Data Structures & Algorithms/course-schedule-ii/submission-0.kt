class Solution {
    fun findOrder(numCourses: Int, prerequisites: Array<IntArray>): IntArray {
        val map = mutableMapOf<Int, MutableList<Int>>()

        for(pair in prerequisites) {
            map.getOrPut(pair[0]) { mutableListOf() }.add(pair[1])
        }

        val visited = mutableSetOf<Int>()
        val doable = mutableMapOf<Int, Int>()

        fun dfs(course: Int): Boolean {

            if(doable[course] == 1) return true

            if(course in visited) {
                doable[course] = -1
                return false
            }
            
            visited.add(course)

            val list = map[course] ?: run {
                doable[course] = 1
                return true
            }

            val res = mutableListOf<Boolean>()
            for(dep in list) {
                res.add(dfs(dep))
            }

            if(res.any { it == false }) {
                doable[course] = -1
                return false
            } else {
                doable[course] = 1
                return true
            }
        }


        for(i in 0 until numCourses) {
            visited.clear()
            dfs(i)
        }

        if(doable.any{ it.value != 1 }) {
            return intArrayOf()
        } else {
            return doable.keys.toIntArray()
        }
    }
}
