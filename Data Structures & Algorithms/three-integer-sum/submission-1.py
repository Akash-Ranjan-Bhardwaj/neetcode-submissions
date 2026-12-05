class Solution:
    def threeSum(self, nums: List[int]) -> List[List[int]]:
        arr = sorted(nums)
        n = len(arr)

        res = set()   # 👈 use set instead of list

        for k in range(n):
            i = k + 1
            j = n - 1
            target = -arr[k]

            while i < j:
                s = arr[i] + arr[j]
                if s == target:
                    # sort triplet to avoid ordering issues
                    res.add((arr[k], arr[i], arr[j]))
                    i += 1
                    j -= 1
                elif s < target:
                    i += 1
                else:
                    j -= 1

        return list(res)
