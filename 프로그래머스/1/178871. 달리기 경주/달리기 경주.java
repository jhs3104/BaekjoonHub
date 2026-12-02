import java.util.*;

class Solution {
    public String[] solution(String[] players, String[] callings) {
        
        HashMap<String,Integer> rank = new HashMap<>();
        
        for(int i=0;i<players.length; i++){
            rank.put(players[i], i);
        }
        
        for(int j=0; j<callings.length; j++){
            String name = callings[j];
            int cur = rank.get(name);           
            String front = players[cur - 1];    
            rank.put(callings[j], cur - 1);
            rank.put(front, cur);
            players[cur - 1] = name;
            players[cur] = front;
        }
        
        
        return players;
    }
}