class Solution {
    static boolean check(int[] arr,int mid,int threshold){
        int cnt=0;
        for(int i=0 ; i<arr.length ; i++){
            cnt+=Math.ceil((float)arr[i]/mid);
        }
        if(cnt<=threshold) return true;
        else return false;
    }
    public int smallestDivisor(int[] nums, int threshold) {
        int low=1;
        int sum=0;
        for(int i=0 ; i<nums.length ; i++){
            sum+=nums[i];
        }
        int high=sum;
        int ans=0;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(check(nums,mid,threshold)){
                ans=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return ans;
    }
}