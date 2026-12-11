class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n=nums.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0 ; i<n; i++){
            map.put(nums[i],i);
        }
        int ind1=-1;
        int ind2=-1;
        for(int i=0 ; i<n ;i++){
            ind1=i;
            int rem=target-nums[i];
            if(map.containsKey(rem) && map.get(rem)!=ind1){
                ind2=map.get(rem);
                
                break;
            }
        }
        return new int[]{ind1,ind2};
    }
}