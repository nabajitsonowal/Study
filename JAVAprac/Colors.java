import java.util.ArrayList;
import java.util.HashMap;

 class Colors{
    public static void main(String[] args){
        ArrayList<String> rong = new ArrayList<>(5);
        rong.add("Red");
        rong.add("Blue");
        rong.add("Yellow");
        rong.add("Red");
        rong.add("Green");
        
        HashMap<String, Integer> countMap = new HashMap<>();
        for (String color : rong){
                if (countMap.containsKey(color)){
                    countMap.put(color, countMap.get(color) + 1);
                } else {
                    countMap.put(color, 1);
                }
                
        }
        
        System.out.println(countMap);
    }
 }