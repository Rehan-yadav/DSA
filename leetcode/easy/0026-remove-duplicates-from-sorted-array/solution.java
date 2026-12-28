class Solution {
    public int removeDuplicates(int[] nums) {
        int n=nums.length;
        int i=0,j=0;
        while(i<n && j<n){
            if(nums[j]==nums[i]){
                j++;
            }
            else{
                i++;
                nums[i]=nums[j];

            }
        }
        return i+1;
    }
}