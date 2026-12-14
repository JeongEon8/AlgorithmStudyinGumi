# [BOJ - S5] 1268. 임시 반장 정하기


## ⏰ **time**

	15분

## :pushpin: **Algorithm**
- 구현

## ⏲️**Time Complexity**

$O(n^2)$

## :round_pushpin: **Logic**
최대 학생수가 적으니 브루트 포스로 돌려도 시간내로 풀린다.  
1학년부터 비교하면서 같은 반인경우 중복이 되지않게 카운팅한다.
```
int maxCnt = 0;
int banjang = 1;
for (int i = 0; i < n; i++) {
	int cnt = 0;
	for (int j = 0; j < n; j++) {
		if (i == j)
			continue;
		for (int k = 0; k < 5; k++) {
			if (students[i][k] == students[j][k]) {
				cnt++;
				break;
			}
		}
	}
	if (cnt > maxCnt) {
		maxCnt = cnt;
		banjang = i + 1;
	}
}
```

## :black_nib: **Review** 


## 📡**Link**
https://acmicpc.net/problem/1268