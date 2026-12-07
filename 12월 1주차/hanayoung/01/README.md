# [백준 - S5] 11728. 배열 합치기

## ⏰**time**
5분

## :pushpin: **Algorithm**
우선순위큐

## ⏲️**Time Complexity**
$O((N+M)log(N+M))$

## :round_pushpin: **Logic**
1. 정렬할 숫자들 담을 우선순위큐 생성
   ```
   PriorityQueue<Integer> pq = new PriorityQueue<>();
   ```
2. 각각 배열 N, M만큼 돌면서 숫자 담기
  ```
   st = new StringTokenizer(bf.readLine());
        for(int i = 0; i < N; i++) {
            pq.add(Integer.valueOf(st.nextToken()));    
        }
```
3. 하나씩 꺼내서 stringbuilder에 담기
   ```
   while(pq.size() > 0) {
            sb.append(pq.poll()).append(" ");
        }
   ```
4. stringbuilder 출력
```
        System.out.println(sb);
```

## :black_nib: **Review**
- 냅다 백준서버에서 직접 하나씩 쳐서 풀어보기..^^ 대AI 시대에 낯설고 좋구만요

## 📡 Link
- https://acmicpc.net/problem/11728
