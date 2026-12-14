import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int N = Integer.parseInt(br.readLine());
        int K = Integer.parseInt(br.readLine());
        
        if (N <= K) {
            System.out.println(0);
            return;
        }
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] sensors = new int[N];

        for (int i = 0; i < N; i++) {
            sensors[i] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(sensors);

        int[] diff = new int[N - 1];

        for (int i = 0; i < N - 1; i++) {
            diff[i] = sensors[i + 1] - sensors[i];
        }

        Arrays.sort(diff);
        
        int sum = 0;
        for (int i = 0; i < N - K; i++) {
            sum += diff[i];
        }
        
        System.out.println(sum);
    }
}
