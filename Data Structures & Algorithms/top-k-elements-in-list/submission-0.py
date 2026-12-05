class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        mapp = {}

        for num in nums:
            mapp[num] = mapp.get(num, 0) + 1

        # FIX 1: create independent buckets
        arr = [[] for _ in range(len(nums) + 1)]

        # FIX 2: append numbers to correct frequency bucket
        for num, freq in mapp.items():
            arr[freq].append(num)

        ans = []

        # iterate from highest frequency to lowest
        for i in range(len(arr) - 1, 0, -1):
            for num in arr[i]:
                if k > 0:
                    ans.append(num)
                    k -= 1
                else:
                    return ans

        return ans