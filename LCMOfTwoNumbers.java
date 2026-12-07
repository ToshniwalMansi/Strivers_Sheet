class Solution {
    public int LCM(int n1, int n2) {
        int n = n1;
        if(n2 > n1){
            n = n2;
        }

        for(int i = n ; i<n1*n2 ; i++){
            if(i%n1 == 0 && i%n2 == 0){
                return i;
            }
        }

        return n1*n2;
    }
}
