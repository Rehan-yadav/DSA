class Solution {
    public int[] intersection(int[] a, int[] b) {
        int[] freq1=new int[1001];
        int[] freq2=new int[1001];
        for(int i=0 ; i<a.length ; i++){
            freq1[a[i]]++;
        }
        for(int i=0 ; i<b.length ; i++){
            freq2[b[i]]++;
        }
        int cnt=0;
        for(int i=0 ; i<freq1.length ; i++){
            if(freq1[i]>=1 && freq2[i]>=1){
                cnt++;
            }
        }
        int[] ans=new int[cnt];
        int k=0;
        for(int i=0 ; i<freq1.length ; i++){
            if(freq1[i]>=1 && freq2[i]>=1){
                ans[k]=i;
                k++;
            }
        }
        return ans;
    }
}