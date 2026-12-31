class Solution {
    static boolean check(int[] arr,int mid,int m,int k){
        int phool=0;
        int cnt=0;
        for(int i=0 ; i<arr.length ; i++){
            if(arr[i]<=mid){
                cnt++;
            }
            else{
                if(cnt>=k){
                    phool++;
                }
                cnt=0;
            }
            if(cnt==k){
                phool++;
                cnt=0;
            }
        }
        if(cnt>=k) phool++;
        if(phool>=m) return true;
        else return false;
    }
    public int minDays(int[] bloomDay, int m, int k) {
        int n=bloomDay.length;
        if(m*k>n) return -1;
        int min=Integer.MAX_VALUE;
        int max=0;
        for(int i=0;i<bloomDay.length ;i++){
            min=Math.min(min,bloomDay[i]);
            max=Math.max(max,bloomDay[i]);
        }
        int low=min;
        int high=max;
        int ans=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(check(bloomDay,mid,m,k)){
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