import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
	static class Rice {
		int y, x;

		public Rice(int y, int x) {
			this.y = y;
			this.x = x;
		}

	}

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(in.readLine());
		int n = Integer.parseInt(st.nextToken());
		int r = Integer.parseInt(st.nextToken());
		Rice[] rices = new Rice[n];
		for (int i = 0; i < n; i++) {
			st = new StringTokenizer(in.readLine());
			int x = Integer.parseInt(st.nextToken());
			int y = Integer.parseInt(st.nextToken());
			rices[i] = new Rice(y, x);
		}
		int maxCnt = 0;
		int ansY = 0;
		int ansX = 0;
		for (int x = -100; x <= 100; x++) {
			for (int y = -100; y <= 100; y++) {
				int cnt = 0;
				for (Rice rice : rices) {
					int dx = x - rice.x;
					int dy = y - rice.y;
					if (dx * dx + dy * dy <= r * r) {
						cnt++;
					}
				}
				if (cnt > maxCnt) {
					maxCnt = cnt;
					ansY = y;
					ansX = x;
				}
			}
		}
		System.out.println(ansX + " " + ansY);

	}

}
