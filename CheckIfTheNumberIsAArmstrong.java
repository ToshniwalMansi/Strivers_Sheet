class Solution {
    public boolean isArmstrong(int n) {
        int m=n;
        int ans = 0;
        while(m!= 0){
            m = m/10;
            ans++;
        }
        m = n;
        int total = 0;
        while(m != 0){
            int value = m%10 ;
            int power = 1;
            for(int i=0 ; i<ans ; i++){
                power = value*power;
            }
            total = total + power;
            m = m/10 ;
        }

        return total == n;
    }
}
