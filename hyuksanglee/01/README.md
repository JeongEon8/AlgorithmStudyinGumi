# [PGS - Lv2] 01_롤케이크 자르기

## ⏰**time**

- 27분

## :pushpin: **Algorithm**

- set, map

## ⏲️**Time Complexity**

$O(N)$

## :round_pushpin: **Logic**

1. 동생이랑 토핑 개수를 비교하기 위해 set 2개를 만들어준다.
   ```
   Set<Integer> left = new HashSet<>();
           Set<Integer> right = new HashSet<>();
           Map<Integer, Integer> counts = new HashMap<Integer, Integer>();
           // Map<Integer, Integer> count = new HashMap<Integer, Integer>();
           for(int n : topping){
               right.add(n);
               counts.put(n,counts.getOrDefault(n,0)+1);
           }
   ```
2. 초기 세팅으로 동생에게 몰아준 상태로 시작
   - 동생 set에 다 넣어주고 map을 사용해서 각각의 토핑에 몇개가 있는지 체크해준다.
3. 그리고 topping배열에서 하나씩 뽑아서 동생 set에서 빼서 형 set에 넣어준다. 
   - 여기서 동생 토핑을 뺼때 map에 해당 토핑이 0일경우 set에서 제거 해준다.
4. 형 토핑이랑 동생 토핑의 set개수를 비교하고 같으면 결과 값(answer) 값을 올려준다.
5. 만약 형 토핑set 개수가 많을 경우 종료하고 결과를 출력해준다.
   ```
   for(int n : topping){
               left.add(n);
               int count = counts.get(n)-1;
               counts.put(n,count);
               if (count == 0 ){
                   right.remove(n);
               }
               
               if(left.size() == right.size()){
                   answer++;
               }
               else if(left.size() > right.size()){
                   break;
               }
           }
   ```

## :black_nib: **Review**

- 오늘이 프로그래머스 마지막 이제 백준으로 다시 넘어가야지
- 굿바이 프로그래머스

## 📡 Link

https://school.programmers.co.kr/learn/courses/30/lessons/132265
