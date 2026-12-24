import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        String line;

        while ((line = br.readLine()) != null) {
            if (line.trim().isEmpty()) continue;
            
            StringTokenizer st = new StringTokenizer(line);
            int n = Integer.parseInt(st.nextToken()), rlt = 0;
            int k = Integer.parseInt(st.nextToken()), tmp = 0;

            while (n > 0) {
                rlt += n;
                tmp += n;
                n = tmp / k;
                tmp %= k;
            }

            sb.append(rlt).append("\n");
        }

        System.out.print(sb.toString());
    }
}