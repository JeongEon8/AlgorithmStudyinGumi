import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(in.readLine());

		int[][] students = new int[n][5];

		for (int i = 0; i < n; i++) {
			StringTokenizer st = new StringTokenizer(in.readLine());
			for (int j = 0; j < 5; j++) {
				students[i][j] = Integer.parseInt(st.nextToken());
			}
		}
		int maxCnt = 0;
		int banjang = 1;
		for (int i = 0; i < n; i++) {
			int cnt = 0;
			for (int j = 0; j < n; j++) {
				if (i == j)
					continue;
				for (int k = 0; k < 5; k++) {
					if (students[i][k] == students[j][k]) {
						cnt++;
						break;
					}
				}
			}
			if (cnt > maxCnt) {
				maxCnt = cnt;
				banjang = i + 1;
			}
		}
		System.out.println(banjang);

	}

}
