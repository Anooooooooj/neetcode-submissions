class Solution {
    fun islandsAndTreasure(grid: Array<IntArray>) {
        data class State(
            val i: Int,
            val j: Int,
            val level: Int
        )
        val dirs = listOf(listOf(1,0), listOf(0,1), listOf(-1,0), listOf(0,-1))
        val queue = ArrayDeque<State>()
        val inf = Int.MAX_VALUE

        // populate teh queue
        for(i in grid.indices) {
            for(j in grid[i].indices) {
                if(grid[i][j] == 0) {
                    queue.addLast(State(i,j,0))
                }
            }
        }

        while(!queue.isEmpty()) {
            val state = queue.removeFirst()!!
            val i = state.i
            val j = state.j
            val level = state.level

            if(grid[i][j] == inf) {
                grid[i][j] = level
            } else if(grid[i][j] in 1..inf) {
                continue
            }

            for(dir in dirs) {
                val newI = i + dir[0]
                val newJ = j + dir[1]

                if(newI < 0 || newI >= grid.size || newJ < 0 || newJ >= grid[i].size) {
                    continue
                }

                if(grid[newI][newJ] != inf) {
                    continue
                }
                queue.addLast(State(newI, newJ, level +1)) 
            }
        }
    }
}
