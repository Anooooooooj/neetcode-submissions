class Solution {
    fun validTree(n: Int, edges: Array<IntArray>): Boolean {
         val map = mutableMapOf<Int, MutableList<Int>>()

        for(pair in edges) {
            map.getOrPut(pair[0]) { mutableListOf() }.add(pair[1])
            map.getOrPut(pair[1]) { mutableListOf() }.add(pair[0])
        }

        val visited = mutableSetOf<Int>()


        fun dfs(node: Int, previous: Int): Boolean {

            if(node in visited) {
                return false
            }

            visited.add(node)

            val list = map[node] ?: run {
                return true
            }

            val filtered = list.filterNot {  it == previous }
            
            val localRes = mutableListOf<Boolean>()

            for(con in filtered) {
                localRes.add(dfs(con, node))
            }

            if(localRes.any {it == false}) {
                return false
            } else {
                return true
            }
            
        }

        val cycle = !dfs(0, 0)

        if(visited.size != n || cycle) {
            return false
        } else {
            return true
        }
    }
}
