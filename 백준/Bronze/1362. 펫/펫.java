import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int sn = 1;

        while (true) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int o = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());
            if (o == 0 && w == 0) break;
            boolean isDead = false;

            while (true) {
                st = new StringTokenizer(br.readLine());
                char c = st.nextToken().charAt(0);
                int n = Integer.parseInt(st.nextToken());

                if (c == '#' && n == 0) break;

                if (!isDead) {
                    if (c == 'E') w -= n;
                    else if (c == 'F') w += n;
                    if (w <= 0) isDead = true;
                }
            }

            String rlt;
            if (isDead) rlt = "RIP";
            else if (w > o * 0.5 && w < o * 2) rlt = ":-)";
            else rlt = ":-(";
            
            sb.append(sn++).append(' ').append(rlt).append('\n');
        }

        System.out.print(sb);
    }
}