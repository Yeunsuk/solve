import java.util.*;
import java.io.*;

public class Main {
    static class Number implements Comparable<Number> {
        String str;
        int num;

        public Number(int num, String str) {
            this.num = num;
            this.str = str;
        }

        @Override
        public int compareTo(Number o) {
            return this.str.compareTo(o.str);
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int M = Integer.parseInt(st.nextToken());
        int N = Integer.parseInt(st.nextToken());
        List<Number> list = new ArrayList<>();
        StringBuilder sb;

        String[] arr = {
            "zero", "one", "two", "three", "four",
            "five", "six", "seven", "eight", "nine"
        };

        for (int i = M; i <= N; i++) {
            sb = new StringBuilder();
            
            if (i >= 10) sb.append(arr[i / 10]).append(" ");
            sb.append(arr[i % 10]);

            list.add(new Number(i, sb.toString()));
        }

        Collections.sort(list);

        sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i).num).append(" ");
            if ((i + 1) % 10 == 0) sb.append("\n");
        }

        System.out.print(sb);
    }
}