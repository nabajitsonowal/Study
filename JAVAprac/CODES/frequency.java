import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
public class frequency {
    public static void main(String[] args) {
        ArrayList <String> list = new ArrayList<>();
        list.add("apple");
        list.add("orangane");
        list.add("apple");
        list.add("mango");
        list.add("oranga");
        Map<String, Integer> frequencryMap = new HashMap<>();
        for (String fruit : list){

        }
        for (Map.Entry<String, Integer> entry : frequencryMap.entrySet()){
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

    }
}
