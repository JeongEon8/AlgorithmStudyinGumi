package dfs;
import java.io.*;
import java.util.*;

public class Baekjoon1038 {

	static List<Long> arr;

    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(bf.readLine());

        arr = new ArrayList<>();

        for (int i = 0; i <= 9; i++) {
            dfs(i, i);
            arr.add((long) i);
        }

        Collections.sort(arr);

        if (n >= arr.size()) {
            System.out.println(-1);
        } else {
            System.out.println(arr.get(n));
        }
    }

    static void dfs(int n, long total) {
        if (n == 0) {
            return;
        }

        for (int i = 0; i < n; i++) {
            long result = total * 10 + i;
            arr.add(result);
            dfs(i, result);
        }
    }

}
