# [PGS - Lv2] 02_이모티콘 할인행사

## ⏰**time**

35분

## :pushpin: **Algorithm**

- 완전탐색
- DFS
- 중복 순열
- 구현

## ⏲️**Time Complexity**

$O(4^M \times U \times M)$

`M`은 이모티콘 개수, `U`는 사용자 수이다.

각 이모티콘마다 `10, 20, 30, 40%` 중 하나를 선택하므로 할인율 조합은 총

```text
4^M
```

개이다.

각 할인율 조합마다 모든 사용자를 확인하고, 사용자가 구매할 이모티콘을 순회하므로 $O(U \times M)$이 걸린다.

따라서 전체 시간 복잡도는

```text
O(4^M × U × M)
```

이다.

## :round_pushpin: **Logic**

1. DFS를 이용해 각 이모티콘에 `10, 20, 30, 40%` 할인율을 적용하는 모든 경우를 만든다.

   ```java
   for (int rate : RATES) {
       discounts[depth] = rate;
       dfs(depth + 1, discounts);
   }
   ```

2. 모든 이모티콘의 할인율이 결정되면 해당 조합을 평가한다.

   ```java
   if (depth == discounts.length) {
       findBest(discounts);
       return;
   }
   ```

3. 사용자별로 자신의 기준 할인율 이상인 이모티콘만 구매하고 총 구매 금액을 계산한다.

   ```java
   if (discounts[i] >= user[0]) {
       price += emoticons[i] * (100 - discounts[i]) / 100;
   }
   ```

4. 구매 금액이 사용자의 기준 금액 이상이면 플러스 서비스에 가입하고, 그렇지 않으면 매출에 구매 금액을 더한다.

   ```java
   if (price >= user[1]) plus++;
   else sales += price;
   ```

5. 플러스 가입자 수를 최우선으로 비교하고, 가입자 수가 같다면 매출이 더 큰 경우를 정답으로 갱신한다.

   ```java
   if (plus < bestPlus) return;
   else if (plus == bestPlus)
       bestSales = Math.max(sales, bestSales);
   else {
       bestPlus = plus;
       bestSales = sales;
   }
   ```

## :black_nib: **Review**

- 이모티콘 개수가 적고 할인율도 4개로 고정되어 있어 모든 할인율 조합을 완전탐색할 수 있었다.
- 일반적인 조합이 아니라 각 이모티콘마다 4가지 할인율 중 하나를 선택하는 중복 순열 형태로 DFS를 구성했다.
- 문제의 목표가 `가입자 수 최대 → 매출 최대` 순서이므로 두 값을 비교하는 우선순위를 정확하게 구현하는 것이 중요했다.
- 할인율 조합을 먼저 모두 생성하고 사용자별 구매 로직을 별도의 함수로 분리하니 구현이 단순해졌다.

## 📡 Link

https://school.programmers.co.kr/learn/courses/30/lessons/150368
