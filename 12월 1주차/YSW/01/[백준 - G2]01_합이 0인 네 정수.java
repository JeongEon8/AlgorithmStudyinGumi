import java.io.*;
import java.util.*;

public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(br.readLine());
		int[] A = new int[n];
		int[] B = new int[n];
		int[] C = new int[n];
		int[] D = new int[n];

		for (int i = 0; i < n; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			A[i] = Integer.parseInt(st.nextToken());
			B[i] = Integer.parseInt(st.nextToken());
			C[i] = Integer.parseInt(st.nextToken());
			D[i] = Integer.parseInt(st.nextToken());
		}

		int size = n * n;
		int[] ABSums = new int[size];
		int[] CDSums = new int[size];
		int idx = 0;
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				ABSums[idx] = A[i] + B[j];
				CDSums[idx++] = C[i] + D[j];
			}
		}

		Arrays.sort(ABSums);
		Arrays.sort(CDSums);
		long count = 0;
		int left = 0;
		int right = n * n - 1;
		while (left < size && right >= 0) {
			int sum = ABSums[left] + CDSums[right];
			if (sum > 0) {
				right--;
			} else if (sum < 0) {
				left++;
			} else {
				int abSum = ABSums[left];
				int cdSum = CDSums[right];
				long abCount = 0;
				long cdCount = 0;

				while (left < size && ABSums[left] == abSum) {
					left++;
					abCount++;
				}

				while (right >= 0 && CDSums[right] == cdSum) {
					right--;
					cdCount++;
				}

				count += abCount * cdCount;
			}
		}

		System.out.println(count);
	}
}