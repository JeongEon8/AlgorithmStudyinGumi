# [BOJ - G4] 14938. 서강그라운드

## ⏰ **time**

- 40분

## :pushpin: **Algorithm**

- 그래프
- 최단 경로
- 데이크스트라
- 플로이드–워셜

## ⏲️**Time Complexity**

$O(n(n+r)log(n))$

## :round_pushpin: **Logic**

1. 우선순위 큐를 생성하여 현재까지의 이동 비용이 가장 적은 지역부터 탐색할 수 있도록 한다.
2. dist 배열을 생성하고 모든 지역의 최단 거리를 무한대로 초기화한다.
3. 시작 지역의 최단 거리는 0으로 설정하고 우선순위 큐에 삽입한다.
4. 우선순위 큐에서 이동 비용이 가장 적은 지역을 꺼낸다.
5. 이미 갱신된 최단 거리보다 현재 꺼낸 비용이 크다면, 불필요한 탐색이므로 건너뛴다.
6. 현재 지역과 연결된 모든 인접 지역을 확인하면서, 현재 지역까지의 거리와 다음 지역으로 이동하는 비용의 합이 기존 최단 거리보다 작다면 최단 거리를 갱신하고 우선순위 큐에 삽입한다.
7. 우선순위 큐가 빌 때까지 반복하여 시작 지역으로부터 각 지역까지의 최단 거리를 구한다.
8. 모든 지역을 순회하며 시작 지역으로부터의 최단 거리가 수색 범위 m 이하인 지역을 확인한다.
9. 해당 지역에 있는 아이템 개수를 누적하여 합산한다.
10. 수색 범위 내에서 획득할 수 있는 아이템의 총개수를 반환한다.

```java
	private static int dijkstra(int start) {
		PriorityQueue<Node> pq = new PriorityQueue<>();
		int[] dist = new int[n + 1];
		Arrays.fill(dist, INF);
		dist[start] = 0;
		pq.add(new Node(start, 0));

		while (!pq.isEmpty()) {
			Node cur = pq.poll();

			if (dist[cur.to] < cur.cost) {
				continue;
			}

			for (Node next : list[cur.to]) {
				if (dist[next.to] > dist[cur.to] + next.cost) {
					dist[next.to] = dist[cur.to] + next.cost;
					pq.add(new Node(next.to, dist[next.to]));
				}
			}
		}

		int sum = 0;
		for (int i = 1; i <= n; i++) {
			if (dist[i] <= m) {
				sum += items[i];
			}
		}

		return sum;
	}
```

## :black_nib: **Review**

## 📡**Link**

https://acmicpc.net/problem/14938
