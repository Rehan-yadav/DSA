class Solution {
    int countFreq(int[] arr, int target) {
        int n=arr.length;
        int st=-1;
        int end=-1;
        int low=0,high=n-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]==target){
                st=mid;
                high=mid-1;
            }
            else if(arr[mid]>target){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        low=0;
        high=n-1;
         while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]==target){
                end=mid;
                low=mid+1;
            }
            else if(arr[mid]>target){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        if(st==-1 && end==-1) return 0;
        return end-st+1;
    }
}
