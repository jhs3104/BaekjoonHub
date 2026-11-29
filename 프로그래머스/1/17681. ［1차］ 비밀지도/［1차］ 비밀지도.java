class Solution {
    public String[] solution(int n, int[] arr1, int[] arr2) {
        String[] answer = new String[n];
        
        for(int i=0; i<n;i++){
            String a = toBinary(n,arr1[i]);
            String b = toBinary(n,arr2[i]);
            String row="";
            
            for(int j=0; j<n; j++){
                if(a.charAt(j) == '1' || b.charAt(j) == '1' ) row+="#";
                else row += " ";
            }
            answer[i] = row;
           }
        return answer;
    }
    public String toBinary(int n, int num){
        
        String s = "";
        while (num>0){
            s = (num % 2) + s;
            num/=2;
        }         
        while(s.length() < n) s= "0"+s;
        
        return s;
    }
}