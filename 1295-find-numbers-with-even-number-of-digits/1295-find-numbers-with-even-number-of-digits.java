class Solution {
    public int findNumbers(int[] nums) {
        int res=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            int num=nums[i];
            int count=0;
            while(num>0){
                num=num/10;
                count++;
            }
            if(count%2==0){
                res++;
            }
        }
        return res;
    }
}