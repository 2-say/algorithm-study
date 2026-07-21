import java.util.*;

class Solution {
    int removeZeroCount = 0;
    int forCount = 0; 
    public int[] solution(String s) {
        int count = countAfterRemoveZero(s);
        
        while(count > 1) {
            String binary = Integer.toBinaryString(count);
            count = countAfterRemoveZero(binary);
        }
        
        return new int[] {forCount, removeZeroCount};
    }
    
    
    public int countAfterRemoveZero(String s) {
        String before = s;
        s = s.replaceAll("0", "");
        removeZeroCount += (before.length() - s.length());
        forCount++;
        return s.length();
    }

}