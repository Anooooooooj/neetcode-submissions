class Solution {
    fun findRedundantConnection(edges: Array<IntArray>): IntArray {
        val n = edges.size
        val adj = Array(n + 1) { mutableListOf<Int>() }

        fun dfs(node: Int, par: Int, visit: BooleanArray): Boolean {
            if (visit[node]) {
                return true
            }
            visit[node] = true
            for (nei in adj[node]) {
                if (nei == par) continue
                if (dfs(nei, node, visit)) return true
            }
            return false
        }

        for (edge in edges) {
            val u = edge[0]
            val v = edge[1]
            adj[u].add(v)
            adj[v].add(u)
            val visit = BooleanArray(n + 1)

            if (dfs(u, -1, visit)) {
                return intArrayOf(u, v)
            }
        }
        return intArrayOf()

    }
}
