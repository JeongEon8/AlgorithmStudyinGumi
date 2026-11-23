import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

		int k = Integer.parseInt(in.readLine());
		String stick = in.readLine();

		int current = 1;
		int prev = 0;
		int ans = 0;

		for (int i = 1; i < k; i++) {
			if (stick.charAt(i) == stick.charAt(i - 1)) {
				current++;
			} else {
				ans = Math.max(ans, Math.min(prev, current) * 2);
				prev = current;
				current = 1;
			}
		}
		ans = Math.max(ans, Math.min(prev, current) * 2);
		System.out.println(ans);
	}

}
