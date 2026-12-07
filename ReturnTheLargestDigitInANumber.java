class Solution {
    public int largestDigit(int n) {
        int m =n;
        int largest = 0;
        while(m!=0){
            if(largest < m%10){
                largest = m%10;
            }
            m = m/10;
        }

        return largest;
    }
}
