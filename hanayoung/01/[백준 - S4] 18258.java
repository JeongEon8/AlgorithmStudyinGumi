import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws Exception{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());
        StringBuilder sb = new StringBuilder();

        int N = Integer.parseInt(st.nextToken());
        Deque<Integer> q = new ArrayDeque<>();

        for(int n = 0; n < N; n++) {
            st = new StringTokenizer(bf.readLine());
            String command = st.nextToken();

            switch (command) {
                case "push":
                    q.offerLast(Integer.valueOf(st.nextToken()));
                    break;
                case "pop":
                    if(q.size() > 0) {
                        sb.append(q.pollFirst());
                    } else sb.append("-1");
                    break;
                case "size":
                    sb.append(q.size());
                    break;
                case "empty":
                    if(q.size() == 0) sb.append(1);
                    else sb.append(0);
                    break;
                case "front":
                    if(q.size() > 0) sb.append(q.peekFirst());
                    else sb.append(-1);
                    break;
                case "back":
                    if(q.size() > 0) sb.append(q.peekLast());
                    else sb.append(-1);
                    break;
                default:
                    throw new AssertionError();
            }
            if("push".equals(command) != true) sb.append("\n");
        }
        System.out.println(sb);
    }
}
