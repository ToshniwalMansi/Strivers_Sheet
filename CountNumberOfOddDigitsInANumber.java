class Solution {
    public int countOddDigit(int n) {
        if(int n == 0){
            return 0;
        }

        int m = n;
        int value = 0;
        int rem ;
        while(m != 0){
            rem = m%10;
            if(rem % 2 != 0){
                value++;
            }
            m = m/10;
        }

        return value;
    }
}
