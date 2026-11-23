import java.util.*;
class Solution {
    public int solution(int[] topping) {
        int answer = 0;
        Set<Integer> left = new HashSet<>();
        Set<Integer> right = new HashSet<>();
        Map<Integer, Integer> counts = new HashMap<Integer, Integer>();
        // Map<Integer, Integer> count = new HashMap<Integer, Integer>();
        for(int n : topping){
            right.add(n);
            counts.put(n,counts.getOrDefault(n,0)+1);
        }
       
        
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
        
        
        return answer;
    }
}
