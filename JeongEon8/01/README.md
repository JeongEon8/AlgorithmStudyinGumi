# [PGS - Lv1] 01_예산

## ⏰**time**
15분

## :pushpin: **Algorithm**
정렬

## ⏲️**Time Complexity**
$O(NlogN)$

## :round_pushpin: **Logic**
1. 정렬 후 작은 것 순서대로 예산에서 빼가며 더이상 뺼 수 없을 떄, 탈출한다.
   ```cpp
   sort(d.begin(), d.end());
   
   for(int i = 0; i < d.size(); i++)
   {
       if(budget - d[i] >= 0)
       {
           budget -= d[i];
           answer++;
       }
   }
   ```

## :black_nib: **Review**
- 오늘은 11월 22일 일요일!

## 📡 Link
[프로그래머스 Lv1 예산](https://school.programmers.co.kr/learn/courses/30/lessons/12982)
