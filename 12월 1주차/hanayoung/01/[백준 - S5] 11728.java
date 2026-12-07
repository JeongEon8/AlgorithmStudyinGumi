import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws Exception{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());
        StringBuilder sb = new StringBuilder();
        
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        
        st = new StringTokenizer(bf.readLine());
        for(int i = 0; i < N; i++) {
            pq.add(Integer.valueOf(st.nextToken()));    
        }
        st = new StringTokenizer(bf.readLine());
        for(int i = 0; i < M; i++) {
            pq.add(Integer.valueOf(st.nextToken()));    
        }

        while(pq.size() > 0) {
            sb.append(pq.poll()).append(" ");
        }
        
        System.out.println(sb);
    }
}
