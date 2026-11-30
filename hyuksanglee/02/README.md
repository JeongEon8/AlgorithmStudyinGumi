# [BOJ - G5] 02_주사위

## ⏰**time**

- 30분

## :pushpin: **Algorithm**

- 정렬, 수학

## ⏲️**Time Complexity**

$O(N)$ 

## :round_pushpin: **Logic**

1. 면이 3개나오는거, 2개나오는거, 1개나오는거 공식이 있음
   - 면 3개는 제일 위에 4개로 고정
   - 면 2개는 4 * (n - 2) + 4 * (n - 1)
   - 면 1개는 (n - 2) * (n - 2) + 4 * (n - 2) * (n - 1)
2. 눈 마주보는 면에서 작은거 고르고 3개를 작은순으로 정렬
3. 해당 조건에 맞게 계산
   ```
  long n = Long.parseLong(bf.readLine());
        String str = bf.readLine();
        String[] temp = str.split(" ");

        long[] arr = new long[temp.length];

        for (int i = 0; i < temp.length; i++) {
            arr[i] = Long.parseLong(temp[i]);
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
   
          
   ```

## :black_nib: **Review**

- 

## 📡 Link

https://acmicpc.net/problem/1041
