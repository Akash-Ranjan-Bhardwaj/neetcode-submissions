class Solution {
    public int characterReplacement(String s, int k) {
        int l=0;
        int r= 1;
        
        int n= s.length();

        Map<Character,Integer> map= new HashMap<>();
        map.put(s.charAt(0),1);
        int Largest=1;

        while(r<n){
            char ch= s.charAt(r);
            
            if(map.containsKey(ch)){
                map.put(ch, map.get(ch)+1);
            }else{
                map.put(ch, 1);
            }

            if(Largest< map.get(ch)){
                Largest= map.get(ch);
            }

            int len= r-l+1;
            if(len- Largest>k){
                char leftChar = s.charAt(l);
                map.put(leftChar, map.get(leftChar) - 1);
                l++;
            }

            r++;

        }
        return n-l;
    }
}
