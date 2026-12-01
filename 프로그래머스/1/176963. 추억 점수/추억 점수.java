import java.util.*;

class Solution {
    public int[] solution(String[] name, int[] yearning, String[][] photo) {
        int[] answer = new int[photo.length];
        
        HashMap<String,Integer> dic = new HashMap<>();
        for(int i =0; i<name.length; i++){
            dic.put(name[i],yearning[i]);
        }
        
        for(int i=0; i<photo.length; i++){
            int sum = 0;
            for(int j=0; j<photo[i].length; j++){
                sum +=dic.getOrDefault(photo[i][j],0); 
            }
            answer[i] = sum;
        }
        return answer;
    }
}