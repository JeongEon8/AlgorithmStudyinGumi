# [BOJ - G3] 01_불!

## ⏰**time**

- 40분

## :pushpin: **Algorithm**

- bfs
- 우선순위 큐

## ⏲️**Time Complexity**

$O(N^2)$

## :round_pushpin: **Logic**

1. 지훈이의 위치랑 불의 위치를 저장한다.
2. 불의 위치를 먼저 움직여준다
   - 지훈이가 이동하고 나서 불이 지훈이 위치에 올수도 있어서 먼저 불을 이동시킨다면 그 불이 난 자리를 피해서 이동한다.
3. 지훈이 위치를 이동시켜준다.
4. 2~3번을 우선순위 큐에 넣어서 bfs 탐색을 해준다.
   - 우선순위 큐 를 사용하는 이유는 불의 범지을 시간 별로 해서 메모리를 최소화 하기 위해서

- 불의 범짐   
   ```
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
   ```
- 지훈이 이동
   ```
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
   ```

## :black_nib: **Review**

- 백준 그리웠어

## 📡 Link

https://acmicpc.net/problem/4179
