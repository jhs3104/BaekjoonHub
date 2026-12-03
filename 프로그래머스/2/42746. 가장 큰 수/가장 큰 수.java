import java.util.*;
class Solution {
    public String solution(int[] numbers) {
        String answer = "";
        
        String[] ch = new String[numbers.length];
        
        for(int i=0; i<numbers.length; i++){
            ch[i] = String.valueOf(numbers[i]);
        }
        
        Arrays.sort(ch, (a,b) -> (b+a).compareTo(a+b));
        if (ch[0].equals("0")) return "0";
        answer = String.join("",ch);
        
        
        return answer;
    }
}