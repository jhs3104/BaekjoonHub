import java.util.*;

class Solution {
    public int solution(int[] citations) {
        int answer = 0;
        
        Integer[] arr = new Integer[citations.length];
        for (int i = 0; i < citations.length; i++) arr[i] = citations[i];
        Arrays.sort(arr, Comparator.reverseOrder());        
        
        int index = arr.length;
        for(int i=0; i< arr.length; i++){
            if(arr[i] < i+1){
                index = i;
                break;
            } 
        }
        return index;
    }
}