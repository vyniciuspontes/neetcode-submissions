class Solution {
    fun minEatingSpeed(piles: IntArray, h: Int): Int {

        var upperBound = piles.max()
        var lowerBound = 1
        var ans = upperBound

        while (lowerBound <= upperBound) {
            val mid = lowerBound + ((upperBound - lowerBound) / 2)
            val result = check(piles, h, mid)

            if (result <= 0) {
                ans = mid
                upperBound = mid - 1
            } else {
                lowerBound = mid + 1
            }
        }

        return ans
    }

    private fun check(piles: IntArray, h: Int, k: Int): Int {

        val totalOfHoursSpent = piles.sumOf { (it.toLong() + k - 1) / k }

        if(totalOfHoursSpent > h) {
            return 1
        } else if(totalOfHoursSpent <= h) {
            return -1
        }

        return 0
    }
}