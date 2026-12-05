class Solution {
    public boolean checkInclusion(String s1, String s2) {
        
        char[] chArr= s1.toCharArray();
        Arrays.sort(chArr);

        s1= new String(chArr);

        for(int i=s1.length()-1; i< s2.length(); i++){
            int leftIndex= i-(s1.length()-1);
            String tempStr= s2.substring(leftIndex, i+1);
            
            char[] charArray= tempStr.toCharArray();
            Arrays.sort(charArray);

            String sortedString= new String(charArray);

            if(s1.contains(sortedString)){
                return true;
            }
        }
        return false;
    }
}
