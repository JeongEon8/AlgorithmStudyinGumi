# [백준 - 실버 4] 10773. 제로

## ⏰ Time



## 📌 Algorithm
스택

## ⏲️ Time Complexity
𝑂(𝑁)


## 📍 Logic
숫자를 입력받아 0인지 확인한다.
입력받은 숫자가 0이라면 스택의 최상단 원소를 제거한다.
0이 아니라면 해당 숫자를 스택에 추가한다.
모든 숫자를 입력받은 후 스택에 남아 있는 숫자들의 합을 구한다.
계산한 합을 출력한다.

```java
// 0을 입력하면 가장 최근에 입력한 수를 제거한다.
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
int n = Integer.parseInt(br.readLine());
Stack<Integer> st = new Stack<>();

for (int i = 0; i < n; i++) {
    int num = Integer.parseInt(br.readLine());

    if (num == 0) {
        st.pop();
    } else {
        st.add(num);
    }
}

// 스택에 남아 있는 숫자들의 합 계산
int ans = 0;
for (int a : st) {
    ans += a;
}

System.out.println(ans);
```

## 🖋️ Review


## 📡 Link

https://www.acmicpc.net/problem/10773
