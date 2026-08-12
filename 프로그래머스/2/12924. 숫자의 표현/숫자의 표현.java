import java.util.*;

class Solution {
    int answer = 0;
    public int solution(int n) {
        int i = 1;
        while(i <= n) {
            int sum = 0;
            
            for(int j = i; j <= n; j++) {
                sum += j;
                
                if(sum == n) {
                    answer++;
                    break;
                }
                if(sum > n) break;
            }
            
            i++;
        }
        
        return answer;
    }
}