class Solution {
    int N;
    long answer = 0;
    int[] DP;
    public long solution(int n) {
        DP = new int[100000];
        DP[1] = 1;
        DP[2] = 2;
        
        for(int i = 3; i <= n; i++) {
            DP[i] = (DP[i - 1] + DP[i - 2])  % 1234567 ;
        }
        
        return DP[n];
    }
}