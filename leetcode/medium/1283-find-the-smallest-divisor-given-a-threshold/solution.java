class Solution {
    static boolean check(int[] arr,long mid,int threshold){
        long cnt=0;
        for(int i=0 ; i<arr.length ; i++){
            cnt+=Math.ceil((float)arr[i]/mid);
        }
        if(cnt<=threshold) return true;
        else return false;
    }
    public int smallestDivisor(int[] nums, int threshold) {
        long low=1;
        long sum=0;
        for(int i=0 ; i<nums.length ; i++){
            sum+=nums[i];
        }
        long high=sum;
        long ans=0;
        while(low<=high){
            long mid=low+(high-low)/2;
            if(check(nums,mid,threshold)){
                ans=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return (int)ans;
    }
}