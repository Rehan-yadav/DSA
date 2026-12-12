class Solution {
    public void nextPermutation(int[] nums) {
        int n=nums.length;
        int ind1=-1;
        for(int i=n-1 ; i>0 ; i--){
            if(nums[i]>nums[i-1]){
                ind1=i-1;
                break;
            }
        }
        System.out.print(ind1);
        int ind2=-1;
        if(ind1==-1){
            int left=0,right=n-1;
            while(left<=right){
                int temp=nums[left];
                nums[left]=nums[right];
                nums[right]=temp;
                left++;
                right--;
            }
            return;
        }
        int min=nums[ind1];
        for(int i=n-1 ; i>ind1 ;i--){
            if(min<nums[i]){
                ind2=i;
                break;
            }
        }
        int temp=nums[ind1];
        nums[ind1]=nums[ind2];
        nums[ind2]=temp;
        Arrays.sort(nums,ind1+1,n);

    }
}