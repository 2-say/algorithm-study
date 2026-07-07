import java.util.*;

class Solution {
    boolean[][] MAP;
    int answer;
    int N;
    
    public int solution(int n) {
        N = n;
        MAP = new boolean[n][n];
        nqueen(0, 0);
        return answer;
    }
    
    public void nqueen(int curY, int count) {
        if(curY >= MAP.length) {
            if(N == count) answer++;
            return;
        }

        for(int i = 0; i < MAP.length; i++) {
            if (!MAP[curY][i] && validate(curY, i))
            {
                MAP[curY][i] = true;
                nqueen(curY + 1, count + 1);
                MAP[curY][i] = false;
            }
        }
    }
    
    public boolean validate(int y, int x) {
        for(int i = 0; i < MAP.length; i++) {
            if(i != x && MAP[y][i]) return false;
            if(i != y && MAP[i][x]) return false;
        }
        
        int[] dy = {-1, -1, 1, 1}, dx = {-1, 1, -1, 1};
        
        for(int i = 0; i < 4; i++) {
            int curY = y, curX = x;
            
            while(true) {
                curY += dy[i];
                curX += dx[i];
                if(curY >= MAP.length || curY < 0) break;
                if(curX >= MAP.length || curX < 0) break;
                if(MAP[curY][curX]) return false;
            }
        }
        
        return true;
    }
}



