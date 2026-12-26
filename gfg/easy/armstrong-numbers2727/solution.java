class Solution {
    public boolean armstrongNumber(int n) {
        int arm=0;
        int num=n;
        int cnt=0;
        while(num!=0){
            cnt++;
            num/=10;
        }
        num=n;
        while(num!=0){
            int rem=num%10;
            arm+=Math.pow(rem,cnt);
            num/=10;
        }
        return arm==n;
    }
}