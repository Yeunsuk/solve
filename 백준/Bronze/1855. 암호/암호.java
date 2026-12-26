import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int k = Integer.parseInt(br.readLine().trim()), idx = 0;
        String s = br.readLine().trim();
        int rows = s.length() / k;

        StringBuilder sb = new StringBuilder();
        char[][] arr = new char[rows][k];

        for (int r = 0; r < rows; r++) {
            if (r % 2 == 0) for (int c = 0; c < k; c++) arr[r][c] = s.charAt(idx++);
            else for (int c = k - 1; c >= 0; c--) arr[r][c] = s.charAt(idx++);
        }

        
        for (int c = 0; c < k; c++) for (int r = 0; r < rows; r++) sb.append(arr[r][c]);
        System.out.print(sb.toString());
    }
}