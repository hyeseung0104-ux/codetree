import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine()); // 식당의 수
        long[] restaurant = new long[n];

        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            restaurant[i] = Long.parseLong(st.nextToken());
        }

        st = new StringTokenizer(br.readLine());
        long leader = Long.parseLong(st.nextToken());
        long member = Long.parseLong(st.nextToken());

        long cnt = 0;

        for (int i = 0; i < n; i++) {
            restaurant[i] -= leader;
            cnt++;

            if (restaurant[i] > 0) {
                if (restaurant[i] % member == 0) {
                    cnt += restaurant[i] / member;
                } else {
                    cnt += restaurant[i] / member + 1;
                }
            }
        }

        System.out.println(cnt);
    }
}