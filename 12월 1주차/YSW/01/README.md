# [BOJ - G2] 7453. 합이 0인 네 정수

## ⏰ **time**

- 40분

## :pushpin: **Algorithm**

- 정렬
- 두 포인터
- 중간에서 만나기

## ⏲️**Time Complexity**

$O(n^2 log n)$

## :round_pushpin: **Logic**

1. 브루트포스로 네 배열의 모든 원소 조합을 확인하면 시간 복잡도가 O(N^4)이므로, 두 배열씩 묶어 합을 미리 계산하는 중간에서 만나기 알고리즘을 사용한다. 먼저 A와 B의 모든 원소 조합에 대한 합을 계산하여 ABSums 배열에 저장한다. 동일하게 C와 D의 모든 원소 조합에 대한 합을 계산하여 CDSums 배열에 저장한다.
2. 계산한 ABSums와 CDSums를 각각 오름차순으로 정렬한다.
3. 투 포인터를 이용한 합 계산한다. 합이 0보다 큰 경우 합을 감소시켜야 하므로 CDSums의 큰 값을 줄이기 위해 right를 감소시키고 합이 0보다 작은 경우 합을 증가시켜야 하므로 ABSums의 작은 값을 키우기 위해 left를 증가시킨다. 합이 0인 경우는 ABSums에서 ABSums[left] 같은 값을 가지는 원소의 개수를 abCount에 저장하고 CDSums에서 CDSums[right] 같은 값을 가지는 원소의 개수를 cdCount저장한다. 두 값의 모든 조합이 합을 0으로 만들기 때문에 abCount \* cdCount를 정답에 더한다.

```java
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				ABSums[idx] = A[i] + B[j];
				CDSums[idx++] = C[i] + D[j];
			}
		}

		Arrays.sort(ABSums);
		Arrays.sort(CDSums);
		long count = 0;
		int left = 0;
		int right = n * n - 1;
		while (left < size && right >= 0) {
			int sum = ABSums[left] + CDSums[right];
			if (sum > 0) {
				right--;
			} else if (sum < 0) {
				left++;
			} else {
				int abSum = ABSums[left];
				int cdSum = CDSums[right];
				long abCount = 0;
				long cdCount = 0;

				while (left < size && ABSums[left] == abSum) {
					left++;
					abCount++;
				}

				while (right >= 0 && CDSums[right] == cdSum) {
					right--;
					cdCount++;
				}

				count += abCount * cdCount;
			}
		}
```

## :black_nib: **Review**

## 📡**Link**

https://acmicpc.net/problem/7453
