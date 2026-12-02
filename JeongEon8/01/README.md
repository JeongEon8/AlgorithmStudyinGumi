# [BOJ - S2] 01_수열의 합

## ⏰**time**
10분

## :pushpin: **Algorithm**
완탐

## ⏲️**Time Complexity**
$O(N)$

## :round_pushpin: **Logic**
1.  t는 수열의 합이므로 t = L(L - 1) / 2
   ```cpp
   for(int i = L; i <= 100; i++) {
       int t = i * (i - 1) / 2;
   
       if((N - t) % i == 0 && (N - t) / i >= 0) {
           start = (N - t) / i;
           count = i;
           break;
       }
   }
   ```

## :black_nib: **Review**
- 웰컴백 백준

## 📡 Link
[BOJ-S2 수열의 합](https://acmicpc.net/problem/1024)
