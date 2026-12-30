class Solution {
    public int findKRotation(int arr[]) {
        int low=0,high=arr.length-1;
        int min=Integer.MAX_VALUE;
        int mini=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[low]<=arr[mid]){
                if(min>arr[low]){
                    min=arr[low];
                    mini=low;
                }
                low=mid+1;
            }
            else{
                if(min>arr[mid]){
                    min=arr[mid];
                    mini=mid;
                }
                high=mid-1;
            }
        }
        return mini;
        
    }
}