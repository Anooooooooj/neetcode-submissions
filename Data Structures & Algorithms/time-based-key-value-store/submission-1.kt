class TimeMap() {
    val map = mutableMapOf<String, List<Pair<Int, String>>>()

    fun set(key: String, value: String, timestamp: Int) {
        map[key] = (map[key] ?: emptyList()) + listOf(Pair(timestamp,value))
    }

    fun get(key: String, timestamp: Int): String {
        val list = map[key]

        if(list == null || list.isEmpty()) {
            return ""
        }

        val index = list.binarySearchBy(timestamp) { it.first }

        if(index < 0) {
            val actualPos = -index - 1
            
            val pair = list.getOrNull(actualPos - 1)
            return if(pair == null) {
                ""
            } else {
                pair.second
            }
            
        } else {
            return list[index].second
        } 
    }
}
