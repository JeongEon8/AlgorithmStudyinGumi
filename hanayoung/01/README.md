# [백준 - S4] 18256. 큐 2

## ⏰**time**
15분

## :pushpin: **Algorithm**
큐

## ⏲️**Time Complexity**
$O(N)$

## :round_pushpin: **Logic**
1. 출력해야할 것들은 StringBuilder에 담기
   ```
           StringBuilder sb = new StringBuilder();
   ```
2. 앞 뒤로 값을 읽기 위해서 deque 자료구조 사용
  ```
Deque<Integer> q = new ArrayDeque<>();
```
3. 명령어 하나씩 받아서 작동하기
4. push의 경우 다음 token을 integer화해서 큐의 마지막에 넣기
5. pop은 pollFirst로 앞에 값 꺼내기
6. front는 peekFirst로, back은 peekLast로 각각 값 꺼내기
   ```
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
   ```
   7. 공통적으로 등장하는 append("\n")는 push빼고 진행되므로 처리
      ```
      if("push".equals(command) != true) sb.append("\n");
      ```

## :black_nib: **Review**
- 시간초과나서 일반 queue에서 자료구조 변경. deque, ArrayDeque는 낯선데 좋은 친구구만

## 📡 Link
- https://acmicpc.net/problem/18258
