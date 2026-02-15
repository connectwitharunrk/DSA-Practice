package arrays

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    val nums = intArrayOf(1,2,3,1,1,3)
    val solution = Solution()
    val result = solution.numIdenticalPairs(nums)
    println(result)
}


class Solution {
    fun numIdenticalPairs(nums: IntArray): Int {
        val frequencyMap = mutableMapOf<Int, Int>()
        var count = 0
        for(num in nums) {
            var currentFreq = frequencyMap.getOrDefault(num, 0)
            count += currentFreq
            frequencyMap[num] = currentFreq + 1
        }
        return count
    }
}