# [BOJ - S3] 01_한국이 그리울 땐 서버에 접속하지

## ⏰**time**
15분

## :pushpin: **Algorithm**
문자열

## ⏲️**Time Complexity**
$O(N)$

## :round_pushpin: **Logic**
1. 주어진 문자열 s에서 '*'를 기준으로 앞부분과 뒷부분을 분리하고, 입력받는 n개의 문자열이 앞부분으로 시작하고 뒷부분으로 끝나며 두 부분의 길이 합보다 크거나 같은지 판별
   ```cpp
   while (n--) {
   	string cmp=""; 
   	cin >> cmp;
   	if (part1.size() + part2.size() > cmp.size()) {
            cout << "NE\n";
        }
   	else if (cmp.find(part1) == 0) {
   		string ex = cmp.substr(cmp.size() - (part2.size()));
   		if (ex == part2) {
                cout << "DA\n";
            }
   		else {
                cout << "NE\n";
            }
   	}
   	else {
            cout << "NE\n";
        }
   }
   ```

## :black_nib: **Review**
- 

## 📡 Link
[백준 실버3](https://acmicpc.net/problem/9996)
