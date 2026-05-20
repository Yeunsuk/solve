import java.util.Arrays;

class Solution {
    public int solution(int[][] routes) {
        Arrays.sort(routes, (o1, o2) -> Integer.compare(o1[1], o2[1]));
        int pos = -30001, cnt = 0; 
        
        for(int[] route : routes) {
            int start = route[0];
            int end = route[1];
            
            if(start > pos) {
                pos = end;
                cnt++;
            }
        }
        
        return cnt;
    }
}