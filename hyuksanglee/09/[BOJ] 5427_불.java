import java.io.*;
import java.util.*;

public class Main {

    static int[] dx = {1, 0, -1, 0};
    static int[] dy = {0, 1, 0, -1};
    static int w, h;
    static char[][] map;

    static class Info {
        int x, y, count;

        Info(int x, int y, int count) {
            this.x = x;
            this.y = y;
            this.count = count;
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(in.readLine());

        for (int t = 0; t < T; t++) {
            String[] input = in.readLine().split(" ");
            w = Integer.parseInt(input[0]);
            h = Integer.parseInt(input[1]);
            map = new char[h][w];

            Queue<Info> fireQ = new ArrayDeque<>();  
            Queue<Info> manQ = new ArrayDeque<>();   

            for (int i = 0; i < h; i++) {
                String str = in.readLine();
                for (int j = 0; j < w; j++) {
                    map[i][j] = str.charAt(j);
                    if (map[i][j] == '@') {
                        manQ.add(new Info(j, i, 0));  // (x, y)
                    } else if (map[i][j] == '*') {
                        fireQ.add(new Info(j, i, 0));
                    }
                }
            }

            bfs(fireQ, manQ);
        }
    }

    static void bfs(Queue<Info> fireQ, Queue<Info> manQ) {
        boolean[][] visited = new boolean[h][w]; 
        for (Info m : manQ) visited[m.y][m.x] = true;

        while (!manQ.isEmpty()) {

           
            int fireSize = fireQ.size();
            for (int i = 0; i < fireSize; i++) {
                Info f = fireQ.poll();
                for (int d = 0; d < 4; d++) {
                    int nx = f.x + dx[d];
                    int ny = f.y + dy[d];
                    if (nx < 0 || nx >= w || ny < 0 || ny >= h) continue;
                    if (map[ny][nx] == '.' || map[ny][nx] == '@') {
                        map[ny][nx] = '*';
                        fireQ.add(new Info(nx, ny, f.count + 1));
                    }
                }
            }

           
            int manSize = manQ.size();
            for (int i = 0; i < manSize; i++) {
                Info m = manQ.poll();

                for (int d = 0; d < 4; d++) {
                    int nx = m.x + dx[d];
                    int ny = m.y + dy[d];

                    if (nx < 0 || nx >= w || ny < 0 || ny >= h) {
                        System.out.println(m.count + 1);
                        return;
                    }

                    if (!visited[ny][nx] && map[ny][nx] == '.') {
                        visited[ny][nx] = true;
                        manQ.add(new Info(nx, ny, m.count + 1));
                    }
                }
            }
        }

        System.out.println("IMPOSSIBLE");
    }
}
