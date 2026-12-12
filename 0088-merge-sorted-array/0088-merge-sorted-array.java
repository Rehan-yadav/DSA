class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i=m-1,j=n-1;
        if(n==0) return;
        if(m==0){
            for(int l=0 ; l<nums1.length ; l++){
                nums1[l]=nums2[l];
            }
            return;
        }
        int k=nums1.length-1;
        while(i>=0 && j>=0 && k>=0){
            if(nums1[i]<=nums2[j]){
                nums1[k]=nums2[j];
                k--;
                j--;
            }
            else{
                nums1[k]=nums1[i];
                i--;
                k--;
            }
        }
        while(i>=0){
            nums1[k]=nums1[i];
            i--;
            k--;
        }
        while(j>=0){
            nums1[k]=nums2[j];
            j--;
            k--;
        }
    }
}