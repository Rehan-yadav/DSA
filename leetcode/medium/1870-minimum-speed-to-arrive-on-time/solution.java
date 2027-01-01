class Solution {
    static boolean check(int[] arr,long mid,double hour){
        double ghante=0;
         for(int i=0 ; i<arr.length-1 ; i++){
            ghante+=Math.ceil((double)arr[i]/mid);
            
         }
         ghante+=(double)arr[arr.length-1]/mid;
         if(ghante<=hour) return true;
         else return false;

    }
    public int minSpeedOnTime(int[] dist, double hour) {
        long n=dist.length;
        long low=1;
        
        long high=10000000;
        long ans=-1;
        while(low<=high){
            long mid=low+(high-low)/2;
            if(check(dist,mid,hour)){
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