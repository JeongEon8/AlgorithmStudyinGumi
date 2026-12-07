# [BOJ - G4] 02_수들의 합 4

## ⏰**time**

21분

## :pushpin: **Algorithm**

- 누적합 (Prefix Sum)
- HashMap

## ⏲️**Time Complexity**

$O(N)$

배열을 한 번 순회하면서 누적합을 계산하고, `HashMap`을 통해 이전 누적합의 등장 횟수를 조회하고 갱신한다.

`HashMap`의 조회 및 삽입은 평균 $O(1)$이므로 전체 시간 복잡도는 평균 $O(N)$이다.

## :round_pushpin: **Logic**

1. 누적합을 이용하면 특정 구간의 합을 두 누적합의 차이로 표현할 수 있다.

   ```text
   prefix[i] - prefix[j] = K
   ```

   이를 정리하면 다음과 같다.

   ```text
   prefix[j] = prefix[i] - K
   ```

   따라서 현재 누적합에서 `K`를 뺀 값이 이전에 등장한 횟수만큼 합이 `K`인 구간이 존재한다.

2. `HashMap`에 누적합의 등장 횟수를 저장한다.

   ```java
   Map<Integer, Integer> map = new HashMap<>();
   map.put(0, 1);
   ```

   시작점부터 현재 위치까지의 누적합 자체가 `K`인 경우도 계산할 수 있도록 초기 누적합 `0`을 미리 저장한다.

3. 배열을 순회하면서 현재 누적합을 계산하고, 합이 `K`인 구간의 개수를 누적한다.

   ```java
   sum += Integer.parseInt(input[i]);

   count += map.getOrDefault(sum - K, 0);

   map.put(sum, map.getOrDefault(sum, 0) + 1);
   ```

   현재 누적합을 저장하기 전에 이전 누적합을 조회해야 한다. 순서가 반대라면 `K == 0`일 때 자기 자신을 참조하여 길이가 0인 구간까지 계산하게 된다.

4. 가능한 구간의 개수는 최대 `N × (N + 1) / 2`이므로 `int` 범위를 초과할 수 있어 `count`를 `long`으로 선언한다.

## :black_nib: **Review**

- 배열에 음수가 포함되어 있어 일반적인 투포인터 방식으로는 구간 합의 증가와 감소를 보장할 수 없다.
- 모든 구간을 직접 탐색하는 대신 누적합의 차이를 이용하여 문제를 이전 누적합을 찾는 문제로 전환했다.
- 동일한 누적합이 여러 번 등장할 수 있으므로 `HashSet`이 아닌 `HashMap`으로 등장 횟수를 관리했다.
- 누적합 `0`의 초기 등록과 현재 누적합의 조회 및 저장 순서가 중요한 예외 처리였다.
- 누적합과 `HashMap`을 결합하여 완전탐색의 $O(N^2)$ 시간 복잡도를 평균 $O(N)$으로 개선할 수 있었다.

## 📡 Link

https://acmicpc.net/problem/2015
