import java.util.*;

class Solution {
    public int solution(int n) {
        String bn = Integer.toBinaryString(n);
        char[] cArr = bn.toCharArray();
        int oc = 0;
        for(char c : cArr) if(c == '1') oc++;
        
        while(true) {
            n++;
            bn = Integer.toBinaryString(n);
            cArr = bn.toCharArray();
            
            int count = 0;
            for(char c : cArr) if(c == '1') count++;
            if(count == oc) return n;
        }
        
    }
}