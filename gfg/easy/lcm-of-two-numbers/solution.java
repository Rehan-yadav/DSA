class Solution {
    public int lcm(int a, int b) {
        int prod=a*b;
        while(a%b!=0){
            int rem=a%b;
            a=b;
            b=rem;
            
        }
        return prod/b;
        
    }
}