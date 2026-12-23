class Solution {
    public int romanToInt(String s) {
        int ans=0;
        for(int i=0;i<s.length();i++){
            int value=val(s.charAt(i));
            if((i+1)<s.length() && value<val(s.charAt(i+1))) ans-=value;
            else ans+=value;
        }
        return ans;
    }
    public int val(char ch){
        if(ch=='I') return 1;
        else if(ch=='V') return 5;
        else if(ch=='X') return 10;
        else if(ch=='L') return 50;
        else if(ch=='C') return 100;
        else if(ch=='D') return 500;
        else if(ch=='M') return 1000;
        return 0;
    }
}