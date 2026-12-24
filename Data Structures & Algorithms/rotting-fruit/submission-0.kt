class Solution {
    fun orangesRotting(grid: Array<IntArray>): Int {
        var fresh = 0

        data class State(
            val i: Int,
            val j: Int,
            val level: Int
        )

        val queue = ArrayDeque<State>()

        val dirs = listOf(listOf(1,0), listOf(0,1), listOf(-1,0), listOf(0,-1))
        var lastLevel = 0

        for(i in grid.indices) {
            for(j in grid[i].indices) {
                if(grid[i][j] == 1) {
                    fresh += 1
                } else if(grid[i][j] == 2) {
                    queue.addLast(State(i,j,0))
                }
            }
        }

        while(!queue.isEmpty()) {
            val state = queue.removeFirst()!!

            val i = state.i
            val j = state.j
            val level = state.level


            if(grid[i][j] == 1) {
                grid[i][j] = 3
                fresh -= 1
                lastLevel = level
            } else if(grid[i][j] == 3) {
                continue
            }

            for(dir in dirs) {
                val newI = i + dir[0]
                val newJ = j + dir[1]

                if(newI < 0 || newI >= grid.size || newJ < 0 || newJ >= grid[i].size) {
                    continue
                }

                if(grid[newI][newJ] != 1) {
                    continue
                }
    
                queue.addLast(State(newI, newJ, level +1)) 
            }
            
        }


        return if(fresh > 0) -1 else lastLevel
    }
}
