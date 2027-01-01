class Solution {
    static boolean check(int[] arr,int mid,int k){
        int cnt=1;
        int last=arr[0];
        for(int i=0; i<arr.length ; i++){
            if((arr[i]-last)>=mid){
                cnt++;
                last=arr[i];
            }
            
        }
        if(cnt>=k) return true;
        else return false;
    }
    public int aggressiveCows(int[] arr, int k) {
        int low=1;
        Arrays.sort(arr);
        int high=arr[arr.length-1]-arr[0];
        int ans=0;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(check(arr,mid,k)){
                ans=mid;
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return ans;
    }
}