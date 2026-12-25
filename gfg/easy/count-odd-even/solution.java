class Solution {
    public int[] countOddEven(int[] arr) {
        int n=arr.length;
        int oddcount=0;
        int evencount=0;
        for(int i=0 ; i<n ; i++){
            if(arr[i]%2!=0){
                oddcount++;
            }
            else{
                evencount++;
            }
        }
        return new int[]{oddcount,evencount};
    }
}