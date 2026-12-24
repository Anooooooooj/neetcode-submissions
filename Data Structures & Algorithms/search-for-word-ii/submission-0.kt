class Solution {
    fun findWords(board: Array<CharArray>, words: Array<String>): List<String> {
       val result = mutableSetOf<String>()

        data class Node(
            val c: Char,
            var isTerminal: Boolean,
            val children: MutableMap<Char, Node>
        )

        val root = Node(
            '#',
            false,
            mutableMapOf()
        )

        fun dfs(i: Int, node: Node?, word: String) {

            if(i == word.length) {
                node?.isTerminal = true
                return 
            }

            if(node == null) return 

            
            val char = word[i]

            if(node.children.contains(char)) {
                dfs(i + 1, node.children[char], word)
            } else {
                val new = Node(
                    char,
                    false,
                    mutableMapOf()
                )
                node.children[char] = new
                dfs(i + 1, new, word)
            }

        }

        for(word in words) {
            dfs(0,root, word)
        }

        // search
        var visited = MutableList(board.size) {
            MutableList<Boolean>(board[0].size) { false }
        }
        val rows = board.size
        val cols = board[0].size
        val charList = mutableListOf<Char>()

        fun traverse(i: Int, j: Int, map: Map<Char,Node>) {
            if(i < 0 || i > rows - 1 || j < 0 || j > cols -1 || visited[i][j] == true) {
                return
            }

            if(map.isEmpty()) return

            val node = map[board[i][j]]

            if(node != null) {
                charList.add(node.c)
                visited[i][j] = true
            } else {
                return 
            }
            

            if(node.isTerminal) {
                result.add(charList.joinToString(""))
                if(node.children.isEmpty()) {
                    charList.removeAt(charList.size - 1)
                    visited[i][j] = false
                    return
                }
            }

            traverse(i + 1, j, node.children)
            traverse(i - 1, j, node.children)
            traverse(i, j + 1, node.children)
            traverse(i, j - 1, node.children)

            charList.removeAt(charList.size - 1)
            visited[i][j] = false
        }


        for(i in board.indices) {
            for(j in board[i].indices) {
                if(root.children.contains(board[i][j])) {

                    visited = MutableList(board.size) {
                        MutableList(board[0].size) { false }
                    }
                    charList.clear()
                    traverse(i,j, root.children)
                }
                
            }
        }

        return result.toList()

        
    }
}
