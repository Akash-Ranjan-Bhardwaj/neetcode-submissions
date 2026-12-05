class Solution {

    private int[] generateHash(String str, int si, int ei){
        int[] hash= new int[26];

        for(int i=si;i<= ei;i++){
            int index= str.charAt(i)-'a';
            hash[index]+=1;
        }
        return hash;
    }

    public boolean checkInclusion(String s1, String s2) {
        int n=s1.length();
        int m= s2.length();

        if(m<n) return false; 

        int[] h1= generateHash(s1,0,n-1);
        int[] h2= generateHash(s2,0, n-1);

        if(Arrays.equals(h1,h2)){
            return true;
        }

        for(int i=n;i<= m-1;i++){
            h2[s2.charAt(i)-'a']+=1;
            h2[s2.charAt(i-n)-'a']-=1;
            if(Arrays.equals(h1, h2)){
                return true;
            }
        }
        return false;
    }
}
