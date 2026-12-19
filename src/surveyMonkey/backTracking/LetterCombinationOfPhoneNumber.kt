package surveyMonkey.backTracking

import kotlin.text.iterator

// leet code 17 - Neet Code video
class LetterCombinationOfPhoneNumber {

    fun letterCombinations(digits: String): List<String> {
        val res: MutableList<String> = mutableListOf()
        val digitsToChar: Map<Char, String> = mapOf(
            '2' to "abc",
            '3' to "def",
            '4' to "ghi",
            '5' to "jkl",
            '6' to "mno",
            '7' to "pqrs",
            '8' to "tuv",
            '9' to "wxyz"
        )

        fun backTrack(i: Int, curStr: String) {
            if(curStr.length == digits.length) {
                res.add(curStr)
                return
            }

            for (c in digitsToChar[digits[i]]!!) {
                backTrack(i+1, curStr + c)
            }

        }

        if (digits.isNotEmpty()) {
            backTrack(0, "")
        }

        return res
    }
}

/*
LeetCode 17 - Letter Combinations of a Phone Number Complexity

N = number of digits
Each digit maps to 3 or 4 letters (7 and 9 have 4, the rest have 3),
so use 4 as the worst case.

Why time is O(4^N · N):
The recursion tree has N levels, and every node branches into at most 4 children:
  level 1: up to 4 nodes
  level 2: up to 4^2 nodes
  ...
  level N: up to 4^N nodes (these are the finished combinations)
The tree has about 4^N nodes in total, since the last level dominates.
Each finished combination is a string of length N, and curStr + c copies
the string at every step, which costs O(N) per node.

Time: O(4^N · N)

Space: O(N)

Reason:
- the recursion goes N levels deep: O(N)
- curStr holds at most N characters at any moment
- the res list holds up to 4^N strings of length N, but that is the
  required output, so it is not counted as extra space

Key idea:
Each digit offers up to 4 letters, so there are up to 4^N combinations.
Backtracking builds every one of them exactly once, and each takes O(N)
to build and store.
*/