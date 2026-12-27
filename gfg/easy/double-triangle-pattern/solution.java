class Solution {
    public void printMirroredBridge(int n) {
        int sp1=0;
        for(int i=n ; i>=1 ; i--){
            for(int j=i ; j>=1 ; j--){
                System.out.print("*");
            }
            for(int j=0 ; j<sp1 ; j++){
                System.out.print(" ");
            }
            for(int j=i ; j>=1 ; j--){
                System.out.print("*");
            }
            sp1+=2;
            System.out.println();
        }
        
        
        int sp2=2*n-2;
        for(int i=1 ; i<=n ; i++){
            for(int j=i ; j>=1 ; j--){
                System.out.print("*");
            }
            for(int j=0 ; j<sp2 ; j++){
                System.out.print(" ");
            }
            for(int j=i ; j>=1 ; j--){
                System.out.print("*");
            }
            sp2-=2;
            System.out.println();
        }
    }
}