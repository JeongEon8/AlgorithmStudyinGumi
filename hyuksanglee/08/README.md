# [PGS - Lv2] 08_올바른 괄호

## ⏰**time**

test

## :pushpin: **Algorithm**

test

## ⏲️**Time Complexity**

$O(N)$ (시간 복잡도를 작성해주세요.)

## :round_pushpin: **Logic**

1. (test
   ```
   for(int i= 0; i<s.length(); i++){
              
              char c = s.charAt(i);
              if(c == '('){
                  count++;
              }else{
                  if(count <= 0){
                      return false;
                  }
                  count--;
              }
          }
          if(count>0){
              return false;
          }
   ```

## :black_nib: **Review**

- (소감을 작성해주세요.)

## 📡 Link

https://school.programmers.co.kr/learn/courses/30/lessons/12909
