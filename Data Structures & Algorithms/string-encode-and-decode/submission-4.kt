class Solution {
    val prime = 11
    fun encode(strs: List<String>): String {
        var result = ""
        strs.forEach {
            val len = it.length
            var str = ""
            str += len.toString()
            str += "#"
            str += it
            result += str
        }
        return result
    }


    fun decode(str: String): List<String> {
        var i = 0

        val list = mutableListOf<String>()
        while(i < str.length) {
            var j = i

            while(str[j] != '#') {
                j++
            }

            val len = str.substring(i..<j).toInt()

    
            list.add(str.substring(j+1..(j+len)))

            i = j + len + 1
            j = i+1
        }

        return list
    }
}
