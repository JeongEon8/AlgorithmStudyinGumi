# [백준 - Gold] 1038. 감소하는 수

## ⏰**time**

- 30분

## :pushpin: **Algorithm**

- dfs

## ⏲️**Time Complexity**

$O(N)$ 

## :round_pushpin: **Logic**

1. 먼저 감소하는 수를 하나씩 1~9까지 탐색하면서 배열에 넣어준다.
    - dfs 탐색으로 이전에 선택한 수보다 작은수를 넣어서 배열에 추가
    - 탐색을 시작하기전에 사용 여부를 체크해서 중복을 막는다
2. 탐색이 다되면 정렬을 시켜주고 찾는 인덱스를 출력해주면 된다.
   ```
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
   
          
   ```

## :black_nib: **Review**

- 

## 📡 Link

https://acmicpc.net/problem/1038
