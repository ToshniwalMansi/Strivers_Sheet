class Solution {
    public int[] divisors(int n) {
        int[] ans = new int[n];
        int order = 0;

        for(int i=1 ; i<=n ; i++){
            if(n%i==0){
                ans[order]  = i;
                order++;
            }
        }

        int[] finalAns = new int[order];
        for(int i=0 ; i<order ; i++){
            finalAns[i] = ans[i];
        }
        return finalAns;
    }
}
