class Solution {
    public int countDigit(int n) {
        if(n == 0){
            return 1;
        }
        int m = n;
        int value = 0;
        while(m != 0){
            m = m%10;
            value++;
        }

        return value;
    }
}
