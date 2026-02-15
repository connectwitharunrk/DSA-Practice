package arrays


fun main() {
    //Input: items = [["phone","blue","pixel"],["computer","silver","lenovo"],["phone","gold","iphone"]],

    // type, color, name

    val ruleKey = "type"
    val ruleValue = "phone"
    val items = mutableListOf<List<String>>()

    //Input: items = [["phone","blue","pixel"],["computer","silver","phone"],["phone","gold","iphone"]],
    // ruleKey = "type", ruleValue = "phone"
    items.add(listOf("phone", "blue", "pixel"))
    items.add(listOf("computer","silver","phone"))
    items.add(listOf("phone","gold","iphone"))
    val solution = Solution1773()
    val result = solution.countMatches(items, ruleKey, ruleValue)
    println(result)
}

// color , silver
class Solution1773 {
    fun countMatches(items: List<List<String>>, ruleKey: String, ruleValue: String): Int {
        var count = 0
        val index = when(ruleKey) {
            "type" -> 0
            "color" -> 1
            else -> 2
        }

        for(i in items.indices) {
            if(items[i].hasRuleValue(index, ruleValue)) { count++ }
        }
        return count
    }

    private fun  List<String>.hasRuleValue(index: Int, ruleValue: String) =  (this[index] == ruleValue)
}