import java.util.*;

class Hash {
    public static void main(String[] args) {
        String[] fruits = {"apple", "orange", "apple",};
        HashMap<String, Integer> map = new HashMap<>();
        for(int i = 0; i < fruits.length; i++) {
            if(map.containsKey(fruits[i])) {
                map.put(fruits[i], map.get(fruits[i ]) + 1);
            } else {
                map.put(fruits[i], 1);
            }
        }
        for(Integer i : map.values()){
            System.out.println(i);
            
        }
        System.out.println(map.get("apple")); 
         System.out.println(map.get("orange")); 
    }
}