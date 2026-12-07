import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        String[] input = br.readLine().split(" ");
        int N = Integer.parseInt(input[0]);
        int K = Integer.parseInt(input[1]);

        input = br.readLine().split(" ");
        
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        
        int sum = 0;
        long count = 0;

        for (int i = 0; i < N; i++) {
            sum += Integer.parseInt(input[i]);

            // 구간 합이 K가 되는 이전 누적합의 개수
            count += map.getOrDefault(sum - K, 0);

            // 현재 누적합의 등장 횟수 증가
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        System.out.println(count);
    }
}
