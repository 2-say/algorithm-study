import java.util.*;

public class Solution {

    int[] INFO;
    int MAX_P = 0;
    int[] ANSWER;
    int[] check;

    public int[] solution(int n, int[] info) {
        INFO = info;
        check = new int[info.length];

        bt(0, n, 0);

        if (MAX_P == 0) {
            return new int[] { -1 };
        }

        return ANSWER;
    }

    public int getScore() {
        int our = 0;
        int apo = 0;

        for (int j = 0; j < INFO.length; j++) {
            if (check[j] == 0 && INFO[j] == 0) {
                continue;
            }

            if (check[j] > INFO[j]) {
                our += (10 - j);
            } else {
                apo += (10 - j);
            }
        }

        return (our - apo);
    }

    public void calculateDiff() {
        int max = getScore();

        if (MAX_P < max) {
            MAX_P = max;
            ANSWER = check.clone();
        } 
        
        else if (MAX_P > 0 && MAX_P == max) {
            for (int i = 10; i >= 0; i--) {
                if (ANSWER[i] != check[i]) {
                    if (ANSWER[i] < check[i]) {
                        ANSWER = check.clone();
                    }
                    break;
                }
            }
        }
    }

    public void bt(int idx, int lc, int point) {
        if (lc <= 0 || idx >= INFO.length) {
            calculateDiff();
            return;
        }

        for (int i = idx; i < INFO.length; i++) {
            int cnt = (i == 10) ? lc : INFO[i] + 1;
            
            if (lc >= cnt) {
                check[i] = cnt;
                bt(i + 1, lc - (cnt), point + (10 - i));
                check[i] = 0;
            }
        }
    }
}