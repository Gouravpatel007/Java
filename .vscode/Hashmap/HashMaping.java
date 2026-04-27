import java.util.*;

public class HashMaping {
    public static void main(String args[]) {
        // country(key), population(value)
        HashMap<String, Integer> map = new HashMap<>();

        // Insertion
        map.put("India", 120);
        map.put("Us",30);
        map.put("China",150);

        System.out.println(map);

        map.put("China", 180);
        System.out.println(map);

        // search
        if(map.containsKey("Cogrgnhina")){
            System.out.println("Key is present in the map");
        }      
        else{
            System.out.println("Key not present");
        }

        System.out.println(map.get("China")); // key exists karti hai
        System.out.println(map.get("Indonesi")); // key exists karti hai


        // Maps in loop      
        // entry set ke throung

        for(Map.Entry<String, Integer> e : map.entrySet()){
                System.out.println(e.getKey());
                System.out.println(e.getValue());
        }

        // map ke through
        Set<String> keys = map.keySet();
        for(String key : keys){
            System.out.println(key + " " + map.get(key));
        }

        //  pair ko remove

        map.remove("China");
        System.out.println(map);

    }
}
