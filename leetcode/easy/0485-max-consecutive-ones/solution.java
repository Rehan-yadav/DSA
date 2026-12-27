class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int n=nums.length;
        int max=0;
        int cnt=0;
        for(int i=0 ; i<n ; i++){
            if(nums[i]==1){
                cnt++;
                if(cnt>max){
                    max=cnt;
                }
            }
            else{
                if(cnt>max){
                    max=cnt;
                }
                cnt=0;
            }
        }
        if(cnt>max){
            max=cnt;
        }
        return max;
    }
}