class Solution {
    public int majorityElement(int[] arr) {
        int n=arr.length;
        int maj=arr[0];
        int cnt=1;
        for(int i=1 ; i<n ; i++){
            if(arr[i]==maj){
                cnt++;
            }
            else{
                cnt--;
                if(cnt<0){
                    maj=arr[i];
                    cnt=1;
                }
            }
        }
        return maj;
    }
}