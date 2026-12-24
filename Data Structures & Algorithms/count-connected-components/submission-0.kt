class Solution {
    fun countComponents(n: Int, edges: Array<IntArray>): Int {
        val map = mutableMapOf<Int, MutableList<Int>>()

        for(pair in edges) {
            map.getOrPut(pair[0]) { mutableListOf() }.add(pair[1])
            map.getOrPut(pair[1]) { mutableListOf() }.add(pair[0])
        }

        val visited = mutableSetOf<Int>()


        fun dfs(node: Int, previous: Int) {

            if(node in visited) {
                return
            }

            visited.add(node)

            val list = map[node] ?: run {
                return
            }

            val filtered = list.filterNot { it == previous }
            
            for(con in filtered) {
                dfs(con, node)
            }
            
        }

        var count = 0
        for(i in 0 until n) {
            if(i !in visited) {
                dfs(i, i)
                count ++
            } 
            
        }
        return count
    }
}
