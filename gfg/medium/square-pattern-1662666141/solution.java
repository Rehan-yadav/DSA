class Solution {
    public ArrayList<ArrayList<Integer>> pattern(int n) {
        ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
        for(int i=0 ; i<2*n-1 ; i++){
            ans.add(new ArrayList<>());
            for(int j=0 ; j<2*n-1 ; j++){
                int left=i;
                int right=2*n-1-i-1;
                int top=j;
                int bottom=2*n-1-j-1;
                int min1=Math.min(left,right);
                int min2=Math.min(bottom,top);
                int min=Math.min(min1,min2);
                //System.out.print(n-min+" ");
                ans.get(i).add(n-min);
            }
            //System.out.println();
        }
        return ans;
    }
}