import java.util.*;

class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
        
        
        Deque<Integer> queue = new ArrayDeque<>();
        
        for(int i = 0 ; i<progresses.length; i++){
            int left = 100-progresses[i];
            int done = left / speeds[i];
            if(left % speeds[i] != 0) done++;
            queue.add(done);
        }
        
        int cur = queue.poll();
        int cnt = 1;
        ArrayList<Integer> result = new ArrayList<>();
        while(!queue.isEmpty()){
            if(cur>= queue.peek()){
                cnt++;
                queue.poll(); 
            } else{
                result.add(cnt);
                cur= queue.poll();
                cnt = 1 ;
            }
        }
        result.add(cnt);
        
        return result.stream().mapToInt(i -> i).toArray();
    }
}