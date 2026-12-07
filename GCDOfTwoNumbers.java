class Solution {
    public int GCD(int n1, int n2) {
        int n = n2;
        if(n1>n2){
            n = n1;
        }

        for(int i = n ; i > 1 ; i--){
            if(n1 % i == 0 && n2 % i == 0){
                return i;
            }
        }

        return 1;
    }
}
