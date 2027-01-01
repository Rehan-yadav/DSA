class Solution {
    static boolean check(int[]arr,long mid,int k){
        long bacche=1;
        long sum=0;
        for(int i=0 ; i<arr.length ; i++){
            if(sum+arr[i]<=mid){
                sum+=arr[i];
            }
            else{
                bacche++;
                sum=arr[i];
            }
        }
        if(bacche<=k) return true;
        else return false;
    }
    public int findPages(int[] arr, int k) {
        int n=arr.length;
        if(k>arr.length) return -1;
        int max=Integer.MIN_VALUE;
        long sum=0;
        for(int i=0 ; i<n ; i++){
            max=Math.max(max,arr[i]);
            sum+=arr[i];
        }
        long low=max;
        long high=sum;
        long ans=-1;
        while(low<=high){
            long mid=low+(high-low)/2;
            if(check(arr,mid,k)){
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