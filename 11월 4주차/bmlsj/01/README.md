# [백준 - S4] 28279. 덱 2

## ⏰ **time**

30분

## :pushpin: **Algorithm**

deque

## ⏲️**Time Complexity**

$O(N)$

## :round_pushpin: **Logic**

노가다..

```java
Deque<Integer> deque = new ArrayDeque<Integer>();

  for (int i = 0; i < N; i++) {

   String[] split = br.readLine().split(" ");
   int num = Integer.parseInt(split[0]);

   if (split.length > 1) {
    int x = Integer.parseInt(split[1]);
    if (num == 1) {
     deque.addFirst(x);
    } else if (num == 2) {
     deque.addLast(x);
    }
   }

   switch (num) {

   case 3: {
    if (!deque.isEmpty()) {
     System.out.println(deque.pollFirst());
    } else {
     System.out.println(-1);
    }
    break;
   }

   case 4: {
    if (!deque.isEmpty()) {
     System.out.println(deque.pollLast());
    } else {
     System.out.println(-1);
    }
    break;
   }
   case 5: {
    System.out.println(deque.size());
    break;
   }

   case 6: {
    if (!deque.isEmpty()) {
     System.out.println(0);
    } else {
     System.out.println(1);
    }
    break;
   }
   case 7: {
    if (!deque.isEmpty()) {
     System.out.println(deque.peek());
    } else {
     System.out.println(-1);
    }
    break;
   }
   case 8: {
    if (!deque.isEmpty()) {
     System.out.println(deque.peekLast());
    } else {
     System.out.println(-1);
    }
    break;
   }
   }
  }
```

## :black_nib: **Review**

아니 실시간 채첨이 안되네.. 고쳐줘 내 백준

## 📡**Link**

- <https://acmicpc.net/problem/28279>
