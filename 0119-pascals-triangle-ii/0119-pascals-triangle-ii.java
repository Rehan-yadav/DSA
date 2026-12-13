class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> ans=new ArrayList<>();
        ans.add(1);
        long res=1;
        long div=1;
        for(int i=rowIndex ;i>=1 ; i--){
            res*=i;
            res/=div;
            div++;
            ans.add((int)res);
        }
        return ans;
    }
}