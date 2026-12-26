import java.util.*;

class Solution {
    public int solution(int[] arr) {
        Arrays.sort(arr);
        int maxValue = arr[arr.length - 1];
        
        for(int i = 2; ; i++) {
            if(isAllMultiple(arr, maxValue * i)) return maxValue * i;
        }
    }
    
    public boolean isAllMultiple(int[] arr, int val) {
        for(int a : arr) {
            if((val % a) != 0) return false;
        }
        return true;
    }
}