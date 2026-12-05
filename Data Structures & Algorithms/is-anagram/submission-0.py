class Solution:
    def isAnagram(self, s: str, t: str) -> bool:

        freq={}

        for ch in s:
            #map.add(ch, map.get(ch)+1)
            freq[ch]= freq.get(ch,0)+1

        for ch in t:
            if ch not in freq:
                return False
                
            freq[ch]-=1
            if freq[ch]==0:
                #map.remove(ch)
                del freq[ch]

        if freq:
            return False

        return True    
        