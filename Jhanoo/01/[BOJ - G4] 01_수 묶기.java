import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        List<Integer> positives = new ArrayList<>();
        List<Integer> negatives = new ArrayList<>();
        boolean hasZero = false;
        int sum = 0;

        for (int i = 0; i < n; i++) {
            int t = Integer.parseInt(br.readLine());
            if (t > 1) positives.add(t);
            else if (t == 1) sum += 1;
            else if (t < 0) negatives.add(t);
            else hasZero = true;
        }

        positives.sort(Comparator.reverseOrder());
        negatives.sort(Comparator.naturalOrder());

        for (int i = 0; i + 1 < positives.size(); i += 2) {
            sum += positives.get(i) * positives.get(i + 1);
        }

        if (positives.size() % 2 == 1) {
            sum += positives.get(positives.size() - 1);
        }

        for (int i = 0; i + 1< negatives.size(); i += 2) {
            sum += negatives.get(i) * negatives.get(i + 1);
        }

        if (negatives.size() % 2 == 1 && !hasZero) {
            sum += negatives.get(negatives.size() - 1);
        }

        System.out.println(sum);
    }
}

