class LRUCache(capacity: Int) {

    var cap = 0
    init {
        cap = capacity
    }
    val map = mutableMapOf<Int, Int>()

    fun get(key: Int): Int {
        val contains = map.contains(key)

        return if(contains) {
            val value = map[key]!!
            map.remove(key)
            map[key] = value
            value
        } else {
            -1
        }

    }

    fun put(key: Int, value: Int) {
        val contains = map.contains(key)
        
        if(contains) {
            map.remove(key)
            map[key] = value
        } else if(map.size >= cap) {
            val first = map.entries.first()!!
            map.remove(first.key)
            map[key] = value
        } else {
            map[key] = value
        }
    
    }
}
