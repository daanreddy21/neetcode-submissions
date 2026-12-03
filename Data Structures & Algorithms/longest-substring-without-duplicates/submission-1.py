
class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        se = set()
        i = 0
        max_len = 0
        for j in range(0,len(s)):
            ch = s[j]
            while ch in se:
                se.remove(s[i])
                i += 1
            se.add(ch)
            max_len = max(max_len, j - i + 1)
        return max_len
