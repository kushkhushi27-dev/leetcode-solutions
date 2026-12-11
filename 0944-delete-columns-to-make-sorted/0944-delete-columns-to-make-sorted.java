class Solution {
    public int minDeletionSize(String[] str) {
        int n=str.length;
        int m=str[0].length();
        int ans=0;
        for(int j=0;j<m;j++){
            for(int i=0;i<n-1;i++){
                if(str[i].charAt(j)>str[i+1].charAt(j)) {
                    ans++;
                    break;
                }
            }
        }
        return ans;
    }
}