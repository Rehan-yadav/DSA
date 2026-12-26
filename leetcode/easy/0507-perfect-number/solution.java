class Solution {
    public boolean checkPerfectNumber(int num) {
        int sum=0;
        for(int i=1; i*i<num ; i++){
            if(num%i==0){
                sum+=i;
                int div=num/i;
                if(div!=i && div!=num){
                    sum+=div;
                }
            }
        }
        return num==sum;
    }
}