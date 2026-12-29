class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> set=new HashSet<>();
        for(int i=0 ; i<nums1.length ; i++){
            set.add(nums1[i]);
        }
        ArrayList<Integer> check=new ArrayList<>();
        for(int i=0 ; i<nums2.length ; i++){
            if(set.contains(nums2[i])){
                check.add(nums2[i]);
                set.remove(nums2[i]);
            }
        }
        int[] ans=new int[check.size()];
        for(int i=0 ; i<ans.length ; i++){
            ans[i]=check.get(i);
        }
        return ans;
    }
}