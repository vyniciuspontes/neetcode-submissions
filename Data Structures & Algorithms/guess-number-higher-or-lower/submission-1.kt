/**
 * Forward declaration of guess API.
 * @param  num   your guess
 * @return       -1 if num is higher than the picked number
 *                1 if num is lower than the picked number
 *               otherwise return 0
 * fun guess(num: Int): Int
 */

class Solution : GuessGame() {
    fun guessNumber(n: Int): Int {

        var l = 1
        var h = n

        while (l <= h) {

            val mid = l + ((h - l)/2)

            val number = guess(mid)

            if(number == -1) {
                h = mid - 1
            } else if(number == 1) {
                l = mid + 1
            } else { 
                return mid 
            }
        }

        return -1
    }
}
