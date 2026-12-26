class Solution {
    public void printFloydTriangle(int n) {
        int pr=1;
        for(int i=1 ; i<=n ; i++){
            for(int j=1; j<=i ; j++){
                System.out.print(pr+" ");
                pr++;
            }
            System.out.println();
        }
    }
}