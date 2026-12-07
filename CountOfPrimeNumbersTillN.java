class Solution {
    public int primeUptoN(int n) {
        int ans = 0;
        for(int i=2 ; i<=n ; i++){
            boolean isPrime = true ;
            for(int j=2 ; j*j <= i ; j++){
                if(i % j == 0){
                    isPrime = false;
                    break;
                }
            }
            if(isPrime){
                ans++;
            }
        }

        return ans;
    }
}
