import java.io.*;
import java.util.*;

public class Main {

    private static int M, N;
    private static int[][] board, dp;
    private static int[] dr = {1, -1, 0, 0};
    private static int[] dc = {0, 0, 1, -1};

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String[] input = br.readLine().split(" ");
        M = Integer.parseInt(input[0]);
        N = Integer.parseInt(input[1]);

        board = new int[M][N];
        dp = new int[M][N];

        for (int i = 0; i < M; i++) {
            input = br.readLine().split(" ");

            for (int j = 0; j < N; j++) {
                board[i][j] = Integer.parseInt(input[j]);
            }
            Arrays.fill(dp[i], -1);
        }

        System.out.println(dfs(0, 0));
    }

    private static int dfs(int r, int c) {
        if (r == M - 1 && c == N - 1)
            return dp[r][c] = 1;

        if (dp[r][c] != -1) {
            return dp[r][c];
        }

        dp[r][c] = 0;

        for (int d = 0; d < 4; d++) {
            int nr = r + dr[d];
            int nc = c + dc[d];

            if (nr < 0 || nr >= M || nc < 0 || nc >= N) continue;
            if (board[nr][nc] >= board[r][c]) continue;

            dp[r][c] += dfs(nr, nc);
        }

        return dp[r][c];
    }
}

