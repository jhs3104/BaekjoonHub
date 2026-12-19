class Solution {
    public int solution(int n, int[] lost, int[] reserve) {
        int answer = 0;
        
        int[] clothes = new int[n + 2];     
        for (int i = 1; i <= n; i++) {
            clothes[i] = 1;                  
        }
        
        for(int s : lost){
            clothes[s] -= 1;
        }
        
        for(int s : reserve){
            clothes[s] += 1;
        }
        
        for (int i = 1; i <= n; i++) {
            if(clothes[i] ==0){
                if(clothes[i-1] == 2){
                    clothes[i] += 1;
                    clothes[i-1] -= 1;
                } else if(clothes[i+1] == 2){
                    clothes[i] += 1;
                    clothes[i+1] -= 1;
                }
            }
        }
        
        for(int cloth: clothes){
            if(cloth>=1){
                answer+=1;
            }
        }
        return answer;
    }
}