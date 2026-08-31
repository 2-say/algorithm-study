import java.util.*;

class Solution {
    int[] M;
    final int MOD = 1234567;
    
    public int solution(int n) {
        M = new int[n + 1];
        Arrays.fill(M, -1);
        
        return fibo(n);
    }
    
    public int fibo(int n) {
        if(n == 1) return 1;
        if(n == 0) return 0;
        
        if(M[n] != -1) {
            return M[n];
        }

        M[n] = (fibo(n-1) + fibo(n-2)) % MOD;
        return M[n];
        
    }
}