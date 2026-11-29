# [BOJ - S5] 2018. 수들의 합 5


## ⏰ **time**

	15분

## :pushpin: **Algorithm**
- 수학
- 투 포인터
## ⏲️**Time Complexity**

$O(n)$

## :round_pushpin: **Logic**
가장 연속된 수를 더하면서 n보다 크면 시작지접을 올리고 작으면 끝지점을 올리는 식으로 필요한 경우만 계산한다.
```
int cnt = 1;
int start = 1;
int end = 1;
int sum = 1;
while(end!= n){
	if(sum==n){
		cnt++;
		end++;
		sum+=end;
	}else if(sum>n){
		sum-=start;
		start++;
	}else{
		end++;
		sum+=end;
	}
}
```

## :black_nib: **Review** 
부활 백준 알고리즘 분류 투 포인터가 아니라 두 포인터라 써있네,,

## 📡**Link**
https://acmicpc.net/problem/2018