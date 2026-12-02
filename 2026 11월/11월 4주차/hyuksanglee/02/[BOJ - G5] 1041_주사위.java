package dfs;
import java.io.*;
import java.util.*;

public class Baekjoon1041 {

	public static void main(String[] args) throws Exception {

        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));

        long n = Long.parseLong(bf.readLine());
        String str = bf.readLine();
        String[] temp = str.split(" ");

        long[] arr = new long[temp.length];
		

        for (int i = 0; i < temp.length; i++) {
            arr[i] = Long.parseLong(temp[i]);
        }

		if (n == 1) {
			Arrays.sort(arr);

		    long sum = 0;
		
		    for (int i = 0; i < 5; i++) {
		        sum += arr[i];
		    }
		
		    System.out.println(sum);
		    return;
		}
        long[] min = new long[3];

        min[0] = Math.min(arr[0], arr[5]);
        min[1] = Math.min(arr[1], arr[4]);
        min[2] = Math.min(arr[2], arr[3]);
        Arrays.sort(min);
        
        long count3 = 4;
        long count2 = 4 * (n - 2) + 4 * (n - 1);
        long count1 = (n - 2) * (n - 2) + 4 * (n - 2) * (n - 1);

        long result = (count3*(min[0]+min[1]+min[2])) + (count2*(min[0]+min[1])) + (count1*(min[0]));
        System.out.println(result);
    }

}


