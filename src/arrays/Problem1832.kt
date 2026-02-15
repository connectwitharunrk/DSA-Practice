package arrays

/**
 * You can edit, run, and share this code.
 * play.kotlinlang.org
 */
fun main() {
    val sentence = "leetcode"
    val solution = Solution1832()
    val result = solution.checkIfPangram(sentence)
    println(result)
}

class Solution1832 {
    fun checkIfPangram(sentence: String): Boolean {
        val charArray = charArrayOf('a', 'b', 'c', 'd', 'e', 'f','g','h','i','j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't',
            'u', 'v', 'w', 'x', 'y', 'z')
        var result = true
        for(i in charArray.indices) {
            if(!sentence.contains(charArray[i])) {
                result = false
            }
        }

        return result
    }

    fun checkIfPangram1(sentence: String): Boolean {
        if (sentence.length < 26) return false

        val set = HashSet<Char>()

        for (ch in sentence) {
            set.add(ch)
        }

        return set.size == 26
    }
}