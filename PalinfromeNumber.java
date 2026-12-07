class Solution {
    public boolean isPalindrome(int n) {
        int m = n;
        int value =0;
        while(m != 0){
            int rem = m%10;
            value = value*10 + rem ;
            m = m/10;
        }

        if(value == n){
            return true;
        }
        return false;
    }
}
