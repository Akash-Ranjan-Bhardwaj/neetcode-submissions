class Solution {
    //i-> index li->last index from where we have to consider a word and serach in dict
    private boolean fnx(int i, int li,String s, List<String> wordDict, Set<String> set,int[][] dp){
        if(i== s.length()){
            return li==s.length();
        }
        if(dp[i][li]!=-1){
            return dp[i][li]==1;
        }

        boolean take= false;
        if(set.contains(s.substring(li,i+1))){
            take= fnx(i+1, i+1,s,wordDict,set,dp);
        }
        if(take){
            dp[i][li]= 1;
            return take;
        } 

        boolean notTake= fnx(i+1, li,s,wordDict,set,dp);

        if(notTake){
            dp[i][li]=1;
        }else{
            dp[i][li]=0;
        }

        return notTake;
    }


    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> set= new HashSet<>();
        int n=s.length();
        int[][] dp= new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                dp[i][j]=-1;
            }
        }

        for(String str: wordDict){
            set.add(str);
        }


        return fnx(0,0,s, wordDict, set,dp) ;

    }
}
