import java.util.*;
class Solution {
    public int[] solution(int[] answers) {
        int[] p1 = {1, 2, 3, 4, 5};
        int[] p2 = {2, 1, 2, 3, 2, 4, 2, 5};
        int[] p3 = {3, 3, 1, 1, 2, 2, 4, 4, 5, 5};
        
        int p1answer = 0;
        int p2answer = 0;
        int p3answer = 0;

        for(int i=0; i< answers.length; i++){
            if(p1[i % p1.length] == answers[i]){
                p1answer++;
            }
            
            if(p2[i % p2.length] == answers[i]){
                p2answer++;
            }
            
            if(p3[i % p3.length] == answers[i]){
                p3answer++;
            }
        }
        int max = Math.max(p1answer, Math.max(p2answer, p3answer));
        ArrayList<Integer> list = new ArrayList<>();
        if (p1answer == max) list.add(1);
        if (p2answer == max) list.add(2);
        if (p3answer == max) list.add(3);
    
        
        int[] answer = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            answer[i] = list.get(i);
        }
        return answer;
    }
}