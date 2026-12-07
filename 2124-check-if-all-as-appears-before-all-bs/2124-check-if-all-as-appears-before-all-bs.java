class Solution {
    public boolean checkString(String s) {
        boolean isb=false;
        for(int i=0 ; i<s.length() ; i++){
            if(isb==true){
                if(s.charAt(i)=='a') return false;
            }
            if(s.charAt(i)=='b') isb=true;
        }
        return true;
    }
}