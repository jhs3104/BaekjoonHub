class Solution {
    public int solution(int[][] sizes) {

        int maxH = 0;
        int maxW = 0;
    
        for(int i=0; i<sizes.length; i++){
            int big = Math.max(sizes[i][0], sizes[i][1]);
            int small = Math.min(sizes[i][0], sizes[i][1]);
            maxW = Math.max(maxW, big);
            maxH = Math.max(maxH, small);                                         
        }
        return maxW*maxH;
    }
}