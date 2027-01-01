class Solution {
    static boolean check(int[] arr, int mid,int k){
        int cnt=1;
        int sum=0;
        for(int i=0 ; i<arr.length ; i++){
            if(sum+arr[i]<=mid){
                sum+=arr[i];
            }
            else{
                cnt++;
                sum=arr[i];
            }
            
        }
        if(cnt<=k) return true;
        else return false;
    }
    public int minTime(int[] arr, int k) {
        int n=arr.length;
        int max=0;
        int sum=0;
        for(int i=0 ; i<n ; i++){
            sum+=arr[i];
            max=Math.max(max,arr[i]);
        }
        int low=max;
        int high=sum;
        int ans=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(check(arr,mid,k)){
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
