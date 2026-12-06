
# [백준 - S5] 1251. 단어 나누기

## ⏰ **time**
10분

## :pushpin: **Algorithm**
브루트포스

## ⏲️ **Time Complexity**
$O(N^3)$

## :round_pushpin: **Logic**
1. 입력받은 문자열의 길이를 구하고, 최종 정답을 저장할 변수 `ans`를 선언한다.
   ```
   int n = input.length();
   String ans = null;
   ```
2. 두 개의 분할 지점 `i`, `j`를 지정하여 문자열을 세 부분으로 나눈다.
   ```
   for (int i = 1; i < n - 1; i++) {
       for (int j = i + 1; j < n; j++) {
   ```
3. `substring()`으로 세 부분의 문자열을 추출하고, 각각 `StringBuilder`의 `reverse()`를 사용해 뒤집는다.
   ```
   String s1 = new StringBuilder(input.substring(0, i)).reverse().toString();
   String s2 = new StringBuilder(input.substring(i, j)).reverse().toString();
   String s3 = new StringBuilder(input.substring(j)).reverse().toString();
   ```
4. 뒤집은 세 문자열을 하나로 합친다.
   ```
   String newWord = s1 + s2 + s3;
   ```
5. `compareTo()`를 사용해 사전순으로 비교하고, 현재까지 가장 앞서는 문자열을 갱신한다.
   ```
   if (ans == null || newWord.compareTo(ans) < 0) {
       ans = newWord;
   }
   ```
6. 모든 분할 경우의 수를 확인한 뒤 최종 정답을 출력한다.
   ```
   System.out.println(ans);
   ```

## :black_nib: **Review**


## 📡 Link
- https://www.acmicpc.net/problem/1251
