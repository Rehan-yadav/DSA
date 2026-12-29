class Solution {
    public boolean isPalindrome(String s) {
        int i=0,j=s.length()-1;
        while(i<=j){
            int ch1=Character.toLowerCase(s.charAt(i));
            int ch2=Character.toLowerCase(s.charAt(j));
            if(((ch1>=97 && ch1<=122) || (ch1>=48 && ch1<=57)) && ((ch2>=97 && ch2<=122) || (ch2>=48 && ch2<=57))){
                if(ch1!=ch2){
                    return false;
                }
                i++;
                j--;
            }
            else if(((ch1>=97 && ch1<=122) || (ch1>=48 && ch1<=57)) ){
                j--;
            }
            else {
                i++;
            }
    
        }
        return true;
    }
}