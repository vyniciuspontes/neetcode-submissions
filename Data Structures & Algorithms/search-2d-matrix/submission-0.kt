class Solution {
    fun searchMatrix(matrix: Array<IntArray>, target: Int): Boolean {

        val rowSize = matrix[0].size

        var arrL = 0
        var arrR = matrix.size - 1

        var arrMid = 0

        while (arrL <= arrR) {

            arrMid = (arrL + arrR) / 2

            if(matrix[arrMid][0] > target) {
                arrR = arrMid - 1
            } else if(matrix[arrMid][rowSize - 1] < target) {
                arrL = arrMid + 1
            } else {
                break
            }
        }

        if(arrL > arrR) {
            return false
        }

        var l = 0
        var r = rowSize - 1

        while (l <= r) {
            val mid = (l + r) / 2

            if(matrix[arrMid][mid] > target) {
                r = mid - 1
            } else if(matrix[arrMid][mid] < target) {
                l = mid + 1
            } else {
                return true
            }
        }

        return false
    }
}