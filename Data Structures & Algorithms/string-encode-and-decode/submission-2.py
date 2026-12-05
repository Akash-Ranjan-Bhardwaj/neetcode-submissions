class Solution:

    def encode(self, strs: List[str]) -> str:
        ans=""

        for s in strs:
            length= len(s)
            temp_str= str(length)+'!'+ s
            ans+=temp_str

        return ans    

    def decode(self, s: str) -> List[str]:
        ans=[]

        i=0
        n=len(s)

        while i<n :

            itr=i
            while s[itr]!='!':
                itr+=1

            num= int(s[i:itr]) 
            i=itr+1

            temp_str= s[i:i+num]

            ans.append(temp_str)
            i=i+num

        return ans       
