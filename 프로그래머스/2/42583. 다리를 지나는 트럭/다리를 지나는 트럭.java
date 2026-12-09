import java.util.*;

class Solution {
    public int solution(int bridge_length, int weight, int[] truck_weights) {
        int answer = 0;
        
        Deque<Integer> queue = new ArrayDeque<>();
        
        for(int weights: truck_weights){
            queue.offer(weights);
        }
        
        int sec = 0;
        int cur_weight =0;
        Deque<Integer> bridge = new ArrayDeque<>();
        for (int i = 0; i < bridge_length; i++) {
           bridge.offer(0);   
        }
        
        while(!queue.isEmpty()){
            sec++;
            cur_weight -= bridge.poll();
            if(cur_weight+queue.peek() <= weight){          
                int truck = queue.poll();
                bridge.offer(truck);
                cur_weight+=truck;
            } else{
                bridge.offer(0);
            }
        }
        
        return sec+bridge_length;
    }
}