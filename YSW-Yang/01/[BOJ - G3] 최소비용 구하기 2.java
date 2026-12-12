import java.io.*;
import java.util.*;

public class Main {
	private static final int INF = 1_000_000_000;

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		int n = Integer.parseInt(br.readLine());
		int m = Integer.parseInt(br.readLine());
		List<int[]>[] graph = new ArrayList[n + 1];
		for (int i = 1; i <= n; i++) {
			graph[i] = new ArrayList<>();
		}

		for (int i = 0; i < m; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			int from = Integer.parseInt(st.nextToken());
			int to = Integer.parseInt(st.nextToken());
			int cost = Integer.parseInt(st.nextToken());
			graph[from].add(new int[] { to, cost });
		}

		StringTokenizer st = new StringTokenizer(br.readLine());
		int start = Integer.parseInt(st.nextToken());
		int target = Integer.parseInt(st.nextToken());
		int[] dist = new int[n + 1];
		int[] parents = new int[n + 1];

		Arrays.fill(dist, INF);

		PriorityQueue<int[]> pq = new PriorityQueue<>((c1, c2) -> Integer.compare(c1[1], c2[1]));
		dist[start] = 0;
		pq.add(new int[] { start, 0 });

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

		sb.append(dist[target]).append('\n').append(path.size()).append('\n');
		for (int p : path) {
			sb.append(p).append(' ');
		}

		System.out.println(sb);
	}
}