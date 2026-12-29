class Solution {
    public int[] productExceptSelf(int[] nums) {
        int res=1;
        int excp=1;
        int zerocount=0;
        int[] ans=new int[nums.length];
        for(int num:nums){
            res*=num;
            if(num!=0) excp*=num;
            if(num==0) zerocount++;
        }
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0)
             {
                if(zerocount==1) ans[i]=excp;
                else ans[i]=0;
             }
            else ans[i]=res/nums[i];
        }
        return ans;
    }
}