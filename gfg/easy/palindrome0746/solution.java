class Solution {
    public boolean isPalindrome(int n) {
            int num=n;
            int rev=0;
            while(num!=0){
                int rem=num%10;
                rev=rev*10+rem;
                num/=10;
            }
            return n==rev;
    }
}