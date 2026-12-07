import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        String[] input = br.readLine().split(" ");
        int N = Integer.parseInt(input[0]);
        int K = Integer.parseInt(input[1]);


        if (N == K) {
            System.out.println(0);
            return;
        }
        
        int[] diff = new int[N - 1];
        
        input = br.readLine().split(" ");
        int prev = Integer.parseInt(input[0]);
        
        for (int i = 0; i < N - 1; i++) {
            int cur = Integer.parseInt(input[i + 1]);
            diff[i] = cur - prev;
            prev = cur;
        }

        Arrays.sort(diff);

        int sum = 0;
        for (int i = 0; i < N - K; i++) {
            sum += diff[i];
        }

        System.out.println(sum);
    }
}
