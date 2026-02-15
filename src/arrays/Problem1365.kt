package arrays

fun main() {

    val nums = intArrayOf(8,1,2,2,3)
    //: [4,0,1,1,3]
    val solution = Solution1365()
    val result = solution.smallerNumbersThanCurrent(nums)
    println(result.toList())
}

class Solution1365 {

    fun smallerNumbersThanCurrent(nums: IntArray): IntArray {
        val count = IntArray(101)
        var result = IntArray(nums.size)
        // 1. count frequency
        for (num in nums) {
            count[num]++
        }

        // 2. Prefix sum
        for(i in 1..100) {
            count[i] += count[i -1]
        }

        // 3. Build result

        for (i in nums.indices) {
            result[i] = if (nums[i] == 0) 0 else count[nums[i] - 1]
        }

        return result
    }

    fun smallerNumbersThanCurrent1(nums: IntArray): IntArray {
        val count = IntArray(101)

        println(nums.toList())
        println("========================")
        // Step 1: Count frequency
        for (num in nums) {
            count[num]++
        }

        println(count.toList())

        println("========================")

        // Step 2: Prefix sum
        for (i in 1..100) {
            count[i] += count[i - 1]
        }
        println(count.toList())

        println("=======================")
        // Step 3: Build result
        val result = IntArray(nums.size)
        for (i in nums.indices) {
            result[i] = if (nums[i] == 0) 0 else count[nums[i] - 1]
        }

        return result
    }
}