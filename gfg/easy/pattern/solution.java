class Solution {
    public void printDiamond(int n) {
        for(int i=1 ; i<=n  ; i++){
            //sp
            for(int j=n-1; j>=i; j--){
                System.out.print(" ");
            }
            for(int j=1 ; j<=i ; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        
        for(int i=1 ; i<=n  ; i++){
            //sp
            for(int j=1; j<=i-1; j++){
                System.out.print(" ");
            }
            for(int j=1 ; j<=n-i+1 ; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}