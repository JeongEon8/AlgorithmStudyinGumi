# [BOJ - G3] 01\_최소비용 구하기 2

## ⏰**time**

- 50분

## :pushpin: **Algorithm**

- 그래프
- 최단 경로
- 데이크스트라
- 역추적

## ⏲️**Time Complexity**

$O((n + m)log n)$

## :round_pushpin: **Logic**

1. 우선순위 큐에서 현재까지 누적 비용이 가장 작은 정점을 꺼낸다.
2. 꺼낸 정점이 목표 정점이라면 최단 거리가 확정된 것이므로 탐색을 종료한다.
3. 현재 정점까지의 거리가 이미 저장된 최단 거리보다 크다면, 이전에 더 짧은 경로로 갱신된 정점이므로 무시한다.
4. 현재 정점과 연결된 모든 인접 정점을 탐색하면서 새로운 경로를 통해 이동하는 비용이 기존 최단 거리보다 작은지 확인한다.
5. 더 짧은 경로를 발견하면 dist[next]에 새로운 최단 거리로 갱신하고 parents[next]에 최단 경로에서 이전에 방문한 정점을 갱신된 거리 정보를 우선순위 큐에 삽입한다.
6. parents 배열을 통해 목표 정점부터 시작해서 현재 정점의 이전 정점으로 이동한다.
7. 시작 정점에 도달하면 역추적을 종료한다. 시작 정점의 부모는 0으로 초기화되어 있기 때문에 cur != 0 조건으로 종료된다.
8. 역추적 과정에서는 목표 정점부터 시작 정점 순서로 저장되므로 Collections.reverse()를 이용해 경로를 뒤집는다.

   ```java
   	while (!pq.isEmpty()) {
   		int[] current = pq.poll();
   		int cur = current[0];
   		int curCost = current[1];

   		if (cur == target) {
   			break;
   		}

   		if (dist[cur] < curCost) {
   			continue;
   		}

   		for (int[] edge : graph[cur]) {
   			int next = edge[0];
   			int nextCost = edge[1];

   			if (dist[next] > dist[cur] + nextCost) {
   				dist[next] = dist[cur] + nextCost;
   				parents[next] = cur;
   				pq.add(new int[] { next, dist[next] });
   			}
   		}
   	}

   	List<Integer> path = new ArrayList<>();
   	for (int cur = target; cur != 0; cur = parents[cur]) {
   		path.add(cur);
   	}
   	Collections.reverse(path);
   ```

## :black_nib: **Review**

## 📡 Link

https://acmicpc.net/problem/11779
