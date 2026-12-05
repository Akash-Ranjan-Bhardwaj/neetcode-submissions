class Solution:

    def generate_key(self, word: str) -> tuple:
        key=[0]*26

        for ch in word:
            key[ord(ch)-ord('a')]+=1

        return tuple(key)    

    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        
        mapp={}

        for word in strs:
            key= self.generate_key(word)
            value= mapp.get(key,[])
            value.append(word)
            mapp[key]= value

        ans=[]

        for key, arr in mapp.items():
            ans.append(arr)

        return ans        
