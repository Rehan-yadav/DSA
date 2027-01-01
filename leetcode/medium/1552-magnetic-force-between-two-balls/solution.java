class Solution {
    static boolean check(int[] arr,int mid,int m){
        int cnt=1;
        int last=arr[0];
        for(int i=1 ; i<arr.length ; i++){
            if(arr[i]-last>=mid){
                cnt++;
                last=arr[i];
            }
        }
        if(cnt>=m) return true;
        else return false;
    }
    public int maxDistance(int[] position, int m) {
        int n=position.length;
        Arrays.sort(position);
        int low=1;
        int high=position[n-1]-position[0];
        int ans=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(check(position,mid,m)){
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