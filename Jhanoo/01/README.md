# [BOJ - Gold IV] 1744_수 묶기

## ⏰**time**

26분

## :pushpin: **Algorithm**

- Greedy
- 정렬

## ⏲️**Time Complexity**

$O(N \log N)$

수의 분류와 합산은 $O(N)$, 양수와 음수 리스트의 정렬은 최대 $O(N \log N)$이므로 전체 시간 복잡도는 $O(N \log N)$이다.

## :round_pushpin: **Logic**

1. 수의 특성에 따라 분류한다.

   - 2 이상의 양수: 곱하는 것이 유리하므로 리스트에 저장
   - 1: 곱하는 것보다 더하는 것이 유리하므로 바로 합산
   - 음수: 두 수를 곱하면 양수가 되므로 리스트에 저장
   - 0: 남는 음수를 상쇄하기 위해 존재 여부만 저장

2. 양수는 내림차순, 음수는 오름차순으로 정렬하여 절댓값이 큰 수끼리 묶을 수 있도록 한다.

   ```
   positives.sort(Comparator.reverseOrder());
   negatives.sort(Comparator.naturalOrder());
   ```

3. 정렬된 각 리스트에서 인접한 두 수를 곱하여 합산한다. 양수와 음수 모두 동일한 방식으로 처리한다.

   ```
   for (int i = 0; i + 1 < positives.size(); i += 2) {
       sum += positives.get(i) * positives.get(i + 1);
   }
   ```

4. 리스트의 크기가 홀수인 경우 남은 수를 처리한다.

   - 양수는 그대로 합산한다.
   - 음수는 0이 존재하면 상쇄하고, 존재하지 않으면 그대로 합산한다.

   ```
   if (positives.size() % 2 == 1) {
       sum += positives.get(positives.size() - 1);
   }
   
   if (negatives.size() % 2 == 1 && !hasZero) {
       sum += negatives.get(negatives.size() - 1);
   }
   ```

## :black_nib: **Review**

- 모든 묶음의 경우의 수를 탐색하지 않고 수의 특성을 이용한 그리디 방식으로 해결했다.
- 2 이상의 양수는 곱하는 것이 유리하지만 1은 더하는 것이 유리하다는 점이 중요했다.
- 절댓값이 큰 수끼리 묶어 곱의 합을 최대화했다.
- 0은 남은 음수를 상쇄하는 용도로만 사용되므로 존재 여부만 관리했다.

## 📡 Link

https://www.acmicpc.net/problem/1744