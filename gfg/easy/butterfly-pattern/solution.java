class Solution {
    public void printButterflyPattern(int n) {
        int sp1=2*(n-1)-1;
        for(int i=1 ; i<n ; i++){
            for(int j=1 ; j<=i ; j++){
                System.out.print("*");
            }
            for(int j=sp1 ; j>=1; j--){
                System.out.print(" ");
            }
            for(int j=1 ; j<=i ; j++){
                System.out.print("*");
            }
            sp1-=2;
            System.out.println();
        }
        for(int i=1 ; i<=2*n-1; i++){
            System.out.print("*");
        }
        System.out.println();
        
        int sp2=1;
        for(int i=n-1 ; i>0 ; i--){
            for(int j=1 ; j<=i ; j++){
                System.out.print("*");
            }
            for(int j=sp2 ; j>=1; j--){
                System.out.print(" ");
            }
            for(int j=1 ; j<=i ; j++){
                System.out.print("*");
            }
            sp2+=2;
            System.out.println();
        }
    }
}