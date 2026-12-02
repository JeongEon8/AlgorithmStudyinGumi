import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

		int n = Integer.parseInt(in.readLine());
		int cnt = 1;
		int start = 1;
		int end = 1;
		int sum = 1;
		while(end!= n){
			if(sum==n){
				cnt++;
				end++;
				sum+=end;
			}else if(sum>n){
				sum-=start;
				start++;
			}else{
				end++;
				sum+=end;
			}
		}
		System.out.println(cnt);

	}

}
