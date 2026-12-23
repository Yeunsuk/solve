import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine(), key = br.readLine();
        if (str == null || key == null) return;

        StringBuilder sb = new StringBuilder(str.length());
        int len = key.length();

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c == ' ') {
                sb.append(' ');
                continue;
            }

            int p = c - 'a';
            int k = key.charAt(i % len) - 'a' + 1;
            int tmp = (p - k + 26) % 26;
            sb.append((char) (tmp + 'a'));
        }

        System.out.print(sb.toString());
    }
}