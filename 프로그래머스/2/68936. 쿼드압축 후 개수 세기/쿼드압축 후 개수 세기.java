class Solution {
    int[] answer = new int[2];
    public int[] solution(int[][] arr) {
        DC(0, 0, arr.length, arr);
        return answer;
    }

    public void DC(int row, int col, int size, int[][] arr) {
        if (flag(row, col, size, arr)) {
            answer[arr[row][col]]++;
            return;
        }
        
        int len = size/2;
        DC(row, col, len, arr);
        DC(row, col+len, len, arr);
        DC(row+len, col, len, arr);
        DC(row+len, col+len, len, arr);
    }

    
    public boolean flag(int row, int col, int size, int[][] arr) {
        int std = arr[row][col];
        for (int i=row; i<row+size; i++) {
            for (int j=col; j<col+size; j++) {
                if (arr[i][j] != std) return false;
            }
        }
        return true;
    }
}