class PrefixTree {
    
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
            mutableMapOf<Char, Node>()
        )
    }

    fun insert(word: String) {

        fun dfs(i: Int, node: Node?) {
            if(node == null) {
                return
            }

            if(word.length == i) {
                node.isTerminal = true
                return 
            }
            val char = word[i]

            if(node.children.contains(char)) {
                dfs(i + 1, node.children[char])
            } else {
                val newNode = Node(
                    char,
                    if(word.length -1 == i) true else false,
                    mutableMapOf<Char, Node>()
                )
                node.children[char] = newNode
                dfs(i + 1, newNode)
            }
        }

        dfs(0, root)
    }

    fun search(word: String): Boolean {
        var result = false

        fun dfs(i: Int, node: Node?) {
            if(node?.isTerminal == true && word.length == i) {
                result = true
                return
            }

            if(node == null || word.length == i) {
                result = false
                return
            }

            val char = word[i]
            if(node == root) {
                if(node.children.contains(char)) {
                    dfs(i +1, node.children[char])
                } else {
                    result = false
                    return
                }    
            } else {
                dfs(i +1, node.children[char])
            }
        }
        dfs(0, root)
        return result
    }

    fun startsWith(prefix: String): Boolean {
        var result = false

        fun dfs(prefix: String, node: Node?) {
        
            

            if(node == null) {
                result = false
                return
            }

            if(prefix.length == 0) {
                result = true
                return
            }

            val char = prefix[0]
            if(node == root) {
                if(node.children.contains(char)) {
                    dfs(prefix.drop(1), node.children[char])
                } else {
                    result = false
                    return
                }    
            } else {
                dfs(prefix.drop(1), node.children[char])
            }
      
        }

        dfs(prefix, root)
        return result 
    }
}
