import java.io.*;
import java.util.*;

public class Main {

    static int R, C;
    static char[][] map;
    static boolean[][] check;
    static int[] point;
    static int[] dr = {1, 0, -1, 0};
    static int[] dc = {0, 1, 0, -1};
    static Queue<Info> fireQueue = new ArrayDeque<>();
    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        String[] input = bf.readLine().split(" ");

        R = Integer.parseInt(input[0]);
        C = Integer.parseInt(input[1]);

        point = new int[2];
        map = new char[R][C];
        check = new boolean[R][C];
        for(int r = 0; r<R; r++){
            String str = bf.readLine();
            for(int c = 0; c < C; c++){
                map[r][c] = str.charAt(c); 
                if(map[r][c] =='J'){
                    point[0] = r;
                    point[1] = c;
                }
                if(map[r][c] == 'F'){
                    fireQueue.add(new Info(r, c, 0));
                }
            }
        }

        

        int result = move(point[0], point[1]);

        if(result == -1){
            System.out.println("IMPOSSIBLE");
        }else{
            System.out.println(result);
        }
    }

    static void fire(){
        int size = fireQueue.size();
    
        for(int i = 0; i < size; i++){
            Info info = fireQueue.poll();
    
            for(int d = 0; d < 4; d++){
                int nr = info.r + dr[d];
                int nc = info.c + dc[d];
    
                if(nr < 0 || nc < 0 || nr >= R || nc >= C){
                    continue;
                }
    
                if(map[nr][nc] == '.' || map[nr][nc] == 'J'){
                    map[nr][nc] = 'F';
                    fireQueue.add(new Info(nr, nc, info.time + 1));
                }
            }
        }
    }

    static void change(int r, int c, char next){
        
        for(int d = 0; d<4; d++){
            int nr = r + dr[d];
            int nc = c + dc[d];
            if( nr < 0 || nc < 0 || nr>=R || nc>=C){
                continue;
            }
            if(map[nr][nc] == '.' || map[nr][nc]== 'J'){
                map[nr][nc]=next;
            }
        }
    }
    static class Info{
        int r;
        int c;
        int time;
        Info(int r, int c, int time){
            this.r = r;
            this.c = c;
            this.time = time;
        }
    }
    static int move(int r, int c){
        PriorityQueue<Info> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.time, b.time)
        );
        
        pq.add(new Info(r, c, 0));
        int current = -1;
        while(!pq.isEmpty()){
            Info info = pq.poll();
            int nr = info.r;
            int nc = info.c;
            int nTime = info.time;

            if(current < nTime){
                fire();
                current = nTime;
            }
            for(int d = 0; d<4; d++){
                int cr = nr + dr[d];
                int cc = nc + dc[d];
                if( cr < 0 || cc < 0 || cr>=R || cc>=C){
                    return nTime+1;
                }
                if(map[cr][cc] == '.' && !check[cr][cc]){
                    check[cr][cc] = true;
                    pq.add(new Info(cr, cc, nTime+1));
                }
            }
        }
        return -1;
    }
}
