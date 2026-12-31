class Solution {
    static boolean check(int[] arr,int mid,int days){
        int weig=0;
        int din=0;
        for(int i=0 ; i<arr.length ; i++){
            if(weig+arr[i]<=mid){
                weig+=arr[i];
            }
            else{
                din++;
                weig=arr[i];
            }
        }
        if(weig!=0) din++;
        if(din<=days) return true;
        else return false;
    }
    public int shipWithinDays(int[] weights, int days) {
        int max=Integer.MIN_VALUE;
        int sum=0;
        for(int i=0 ; i<weights.length ; i++){
            sum+=weights[i];
            if(max<weights[i]) max=weights[i];
        }
        int low=max;
        int high=sum;
        int ans=0;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(check(weights,mid,days)){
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