class Solution {
    fun hasDuplicate(nums: IntArray): Boolean {

        val register = HashSet<Int>(nums.size)

        for (num in nums) {

            if(register.contains(num)) return true
            register.add(num)
        }

        return false

    }
}
