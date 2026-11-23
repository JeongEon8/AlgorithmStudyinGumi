# [PGS - Lv2] 01_[PCCP 기출문제] 2번 석유 시추

## ⏰**time**

40분

## :pushpin: **Algorithm**

- BFS
- 그래프 탐색
- HashSet
- 누적

## ⏲️**Time Complexity**

$O(N \times M)$

`N`은 행의 개수, `M`은 열의 개수이다.

각 칸은 `visited`를 통해 최대 한 번만 방문하므로 전체 BFS 탐색 비용은 $O(N \times M)$이다.

각 석유 덩어리가 걸쳐 있는 열에 석유량을 누적하는 과정까지 포함해도 전체 시간 복잡도는

```
O(N × M)
```

이다.

## :round_pushpin: **Logic**

1. 전체 격자를 순회하면서 아직 방문하지 않은 석유 칸을 찾는다.

2. 석유 칸을 발견하면 BFS로 연결된 하나의 석유 덩어리를 탐색한다.

   ```
   bfs(land, i, j);
   ```

3. BFS를 진행하면서 석유 덩어리의 크기와 해당 덩어리가 걸쳐 있는 열을 구한다.

   ```
   cnt++;
   cols.add(c);
   ```

4. 하나의 석유 덩어리 탐색이 끝나면 해당 덩어리가 걸쳐 있는 모든 열에 덩어리 크기를 누적한다.

   ```
   for (Integer i : cols) {
       oils[i] += cnt;
   }
   ```

5. 모든 석유 덩어리를 처리한 뒤 열별 누적 석유량 중 최댓값을 반환한다.

   ```
   for (int oil : oils)
       answer = Math.max(answer, oil);
   ```

## :black_nib: **Review**

- 각 열마다 BFS를 다시 수행하는 대신, 석유 덩어리를 한 번만 탐색하고 해당 덩어리가 걸쳐 있는 열에 석유량을 누적했다.
- 하나의 석유 덩어리가 같은 열에 여러 칸 존재할 수 있으므로 열 번호는 `HashSet`으로 중복 없이 관리했다.
- 문제를 열 기준이 아니라 석유 덩어리 기준으로 바라보는 것이 핵심이었다.

## 📡 Link

https://school.programmers.co.kr/learn/courses/30/lessons/250136
