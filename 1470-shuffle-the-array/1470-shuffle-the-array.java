class Solution {
    public int[] shuffle(int[] nums, int n) {
        int len=nums.length;
        int[] arr= new int[len];
        int ind=0;
       for(int i=0;i<n;i++){
        arr[ind++]=nums[i];
        arr[ind++]=nums[i+n];
       }

       return arr;
    }
}