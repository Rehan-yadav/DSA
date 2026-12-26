class Solution {
    public int countDigits(int n) {
        int cnt=0;
        if(n==0) return 1;
        while(n!=0){
            cnt++;
            n/=10;
        }
        return cnt;
    }
}