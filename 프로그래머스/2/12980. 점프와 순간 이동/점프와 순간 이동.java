import java.util.*;

public class Solution {
    static int ANSWER = 0;
    
    public int solution(int n) {
        while(n > 0) {
            if(n % 2 == 0) n = n / 2;
            else {
                n--;
                ANSWER++;
            }
        }
        return ANSWER;
    }
}