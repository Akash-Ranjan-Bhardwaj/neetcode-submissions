class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        #start n-2,  highest= prices[n-1]
        # if curr > highest -> highest set
        #      else ans= max(ans, highest- curr)


        ans=0
        n= len(prices)
        highest= prices[n-1]

        for i in range(n-2, -1,-1):
            curr= prices[i]
            if curr> highest:
                highest= curr
            else:
                ans= max(ans, highest-curr)

        return ans            