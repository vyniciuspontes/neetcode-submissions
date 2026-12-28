class Solution {
    fun hasDuplicate(nums: IntArray): Boolean {

        val register = HashMap<Int, Int>(nums.size)

        for (num in nums) {

            register[num] = register.getOrDefault(num, 0) + 1

            if (register.getValue(num) > 1) {
                return true
            }
        }

        return false

    }
}
