/* The isBadVersion API is defined in the parent class VersionControl.
      fun isBadVersion(version: Int) : Boolean {} */

class Solution: VersionControl() {
    override fun firstBadVersion(n: Int) : Int {
        
        var l = 0
        var h = n
        
        //          l! m  h
        // 1, 2, 3, 4, 5, 6


        
        while(l <= h) {

            var mid = l + ((h - l)  / 2)

            val isBad = isBadVersion(mid)
            var isPreviousCorrect = !isBadVersion(mid - 1)

            if(isBad && isPreviousCorrect) {
                return mid               
            }
            if(isBad && !isPreviousCorrect) {
                h = mid - 1
            } else {
                l = mid + 1
            }
        }

        return -1
    }
}
