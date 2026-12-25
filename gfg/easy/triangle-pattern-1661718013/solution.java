class Solution {
    public void printHalfStar(int n) {
        int st=n-1;
        for(int i=1 ; i<=2*n-1 ; i++){
            if(i<=n){
                for(int j=1 ; j<=i ; j++){
                    System.out.print("* ");
                }
            }
            else{
                for(int j=1; j<=st ; j++){
                    System.out.print("* ");
                }
                st--;
            }
            System.out.println();
        }
        
    }
}