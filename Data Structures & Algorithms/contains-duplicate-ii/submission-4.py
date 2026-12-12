class Solution:
    def containsNearbyDuplicate(self, nums: List[int], k: int) -> bool:
        cet=set()
        i=0
        for j in range(len(nums)):
            if j-i>k:
                cet.remove(nums[i]);
                i+=1
            if nums[j] in cet:
                return True
            cet.add(nums[j])
        return False
        