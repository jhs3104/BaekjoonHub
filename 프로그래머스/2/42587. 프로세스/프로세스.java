import java.util.*;

class Solution {
    public int solution(int[] priorities, int location) {
        Deque<int[]> queue = new ArrayDeque<>();
        
        for(int i=0; i<priorities.length; i++){
            queue.offer(new int[]{i, priorities[i]});        
        }
        
        int cnt =0;
        while(!queue.isEmpty()){
            int[] cur = queue.poll();
            boolean hasHigher = false;
            for (int[] p : queue) {
                if(p[1] > cur[1]){
                    hasHigher = true;
                    break;   
                }
            }
            if(hasHigher){
                queue.add(cur);
            } else{
                cnt++;
                if(cur[0] == location){
                    return cnt;
                }
            }
        }
        
        return cnt;
    }
}