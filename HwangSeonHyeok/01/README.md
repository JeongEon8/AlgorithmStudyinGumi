# [BOJ - S5] 26122. 가장 긴 막대 자석


## ⏰ **time**

	15분

## :pushpin: **Algorithm**
- 구현
- 문자열
## ⏲️**Time Complexity**

$O(n)$

## :round_pushpin: **Logic**
연속된 같은 알파벳을 카운팅한다. 이후 다른 알파벳으로 바뀌면 이전 카운팅한 값중 더 작은 값으로 막대 자석을 만들어 길이를 측정한다.
```
int current = 1;
int prev = 0;
int ans = 0;

for (int i = 1; i < k; i++) {
	if (stick.charAt(i) == stick.charAt(i - 1)) {
		current++;
	} else {
		ans = Math.max(ans, Math.min(prev, current) * 2);
		prev = current;
		current = 1;
	}
}
```

## :black_nib: **Review** 

## 📡**Link**
https://acmicpc.net/problem/26122