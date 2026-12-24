class Twitter {

    val follow = mutableMapOf<Int,Set<Int>>()

    val tweets = mutableMapOf<Int, List<Info>>()

    var time = 0

    data class Info(
        val time: Int,
        val id: Int,
    )

    fun postTweet(userId: Int, tweetId: Int) {
        time += 1
        tweets[userId] = listOf(Info(time, tweetId)) + (tweets[userId] ?: emptyList<Info>()) 
    }

    fun getNewsFeed(userId: Int): List<Int> {
        data class Entry(
            val arrayIdx: Int,
            val idx: Int,
            val info: Info
        )

        val priQ = PriorityQueue<Entry>(compareByDescending<Entry>{it.info.time})

        val set = (follow[userId] ?: emptySet())  + setOf(userId)

        val filteredMap = tweets.filterKeys {it in set}

        val tweetList = filteredMap.values.toList()

        for(i in tweetList.indices) {
            val first = tweetList[i].firstOrNull()
            first?.let {
                priQ.offer(
                    Entry(
                        i,
                        0,
                        it
                    )
                )
            }
        }

        var res = mutableListOf<Int>()

        while(!priQ.isEmpty() && res.size < 10) {
            val top = priQ.poll()
            res.add(top.info.id)

            val array = tweetList[top.arrayIdx] ?: continue

            if(top.idx + 1 in array.indices) {
                priQ.offer(Entry(
                    top.arrayIdx, top.idx + 1, tweetList[top.arrayIdx][top.idx + 1]
                ))
            }
        }

        return res 

    }

    fun follow(followerId: Int, followeeId: Int) {
        follow[followerId] = (follow[followerId] ?: emptySet()) + setOf(followeeId)
    }   

    fun unfollow(followerId: Int, followeeId: Int) {
        val set = follow[followerId] ?: return
        if(!set.isEmpty()){
            follow[followerId] = set - setOf(followeeId)
        } 

    }
}
