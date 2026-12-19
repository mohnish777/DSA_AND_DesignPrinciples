package surveyMonkey.kadaneAlgo

// leet code 53 - Neet code video

class MaxSubArray {
    fun maxSubArray(nums: IntArray): Int {
        var currNum = nums[0]
        var maxSum = nums[0]

        for (num in nums) {
            // Either extend the previous array or start a fresh array
            currNum  = maxOf(currNum + num, num)
            maxSum = maxOf(maxSum, currNum)
        }
        return maxSum
    }
}

/*
Time complexity
O(n)

Space Complexity
O(1)
*/