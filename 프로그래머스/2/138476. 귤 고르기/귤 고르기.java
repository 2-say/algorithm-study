import java.util.*;

class Solution {
    class Tan {
        int tn;
        int count;
        
        Tan(int tn, int count) {
            this.tn = tn;
            this.count = count;
        }
    }
    
    Queue<Tan> tQ = new PriorityQueue<>((o1, o2)-> {
        return Integer.compare(o2.count, o1.count);
    });
    
    public int solution(int k, int[] tangerine) {
        int answer = 0;
        Map<Integer, Integer> tMap = new HashMap<>();
        for(int t : tangerine) tMap.put(t, tMap.getOrDefault(t, 0) + 1);
        
        for(Map.Entry<Integer, Integer> entry : tMap.entrySet()) {
            tQ.add(new Tan(entry.getKey(), entry.getValue()));
        }
        
        while(!tQ.isEmpty()) {
            Tan t = tQ.poll();
            k -= t.count;
            answer++;
            if(k <= 0) break;
        }
        
        return answer;
    }
}