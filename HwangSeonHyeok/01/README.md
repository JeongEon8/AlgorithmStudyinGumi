# [BOJ - S5] 30891. 볶음밥 지키기


## ⏰ **time**

	15분

## :pushpin: **Algorithm**
- 구현
- 브루트포싱
- 기하학
## ⏲️**Time Complexity**

$O(n^2)$

## :round_pushpin: **Logic**
모든 좌표에 웍의 중심을 놓고 모든 밥풀까지의 거리를 계산하여 담기는 밥풀수를 계산한다.
```
for (int x = -100; x <= 100; x++) {
	for (int y = -100; y <= 100; y++) {
		int cnt = 0;
		for (Rice rice : rices) {
			int dx = x - rice.x;
			int dy = y - rice.y;
			if (dx * dx + dy * dy <= r * r) {
				cnt++;
			}
		}
		if (cnt > maxCnt) {
			maxCnt = cnt;
			ansY = y;
			ansX = x;
		}
	}
}
```

## :black_nib: **Review** 


## 📡**Link**
https://acmicpc.net/problem/30891