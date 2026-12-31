class Solution {
    static boolean check(int[] arr,long mid,int h){
        long cnt=0;
        for(int i=0; i<arr.length ; i++){
            cnt+=Math.ceil((double)arr[i]/mid);
        }
        if(cnt<=h) return true;
        else return false;
    }
    public int minEatingSpeed(int[] piles, int h) {
        long low=1;
        long max=0;
        for(int i=0;i<piles.length ; i++){
            if(max<piles[i]){
                max=piles[i];
            }
        }
        long high=max;
        long ans=0;
        while(low<=high){
            long mid=low+(high-low)/2;
            if(check(piles,mid,h)){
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