class WordDictionary {
    
    data class Node(
        val c: Char,
        var isTerminal: Boolean,
        val children: MutableMap<Char, Node>
    )

    lateinit var root: Node
    init {
        root = Node(
            '#',
            false,
            mutableMapOf()
        )
    }

    fun addWord(word: String) {
        
        fun dfs(i: Int, node: Node?) {

            if(i == word.length) {
                node?.isTerminal = true
                return 
            }

            if(node == null) return 

            
            val char = word[i]

            if(node.children.contains(char)) {
                dfs(i + 1, node.children[char])
            } else {
                val new = Node(
                    char,
                    false,
                    mutableMapOf()
                )
                node.children[char] = new
                dfs(i + 1, new)
            }

        }

        dfs(0,root)
    }

    fun search(word: String): Boolean {
        val res = false

        fun dfs(i: Int, node: Node?): Boolean {

            if(node == null) return false

            if(node.c == '.' && i == word.length) {
                return true
            } else if(node.isTerminal && i == word.length) {
                return true
            } else if(i == word.length) {
                return false
            }

            val char = word[i]

            if(char == '.') {
                var result = mutableListOf<Boolean>()
                for(entry in node.children) {
                    result.add(dfs(i + 1, entry.value))
                }
                return result.any { it == true }
            } else {
                return dfs(i + 1, node.children[char])
            }

            
        }
        return dfs(0, root)
    }
}
