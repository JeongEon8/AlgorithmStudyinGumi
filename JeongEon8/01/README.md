# [PGS - Lv1] 02_약수의 개수와 덧셈

## ⏰**time**
10분

## :pushpin: **Algorithm**
수학

## ⏲️**Time Complexity**
$O(N)$

## :round_pushpin: **Logic**
1. 약수의 개수가 홀수인 수는 제곱수뿐
2. 제곱수이면 약수의 개수가 홀수라는 뜻이므로 Answer - i
3. 그 외먄 약수의 개수가 짝수 answer + i
   ```cpp
   for (int i = left; i <= right; ++i) {
       int root = static_cast<int>(sqrt(i));
       if (root * root == i) {
           answer -= i;
       } else {
           answer += i;
       }
   }
   ```

## :black_nib: **Review**
- 

## 📡 Link
[프로그래머스 Lv1 약수의 개수와 덧셈](https://school.programmers.co.kr/learn/courses/30/lessons/77884)
