import java.util.HashSet;
import java.util.Iterator;

public class Hashing {
    public static void main(String[] args) {
        
        // creation
        HashSet<Integer>set = new HashSet<Integer>();

        // Insert
        set.add(2);   // list.add(element);
        set.add(3);   
        set.add(4);   
        set.add(2);   

        // size
        System.out.println("Size of set is : " + set.size());

        // Print all element
        System.out.println(set);

        // search - contains

        if(set.contains(2)){
            System.out.println("Set contains 2");
        }
        if(!set.contains(5)){
            System.out.println("does not contain");
        }

        // Delete   
        set.remove(2);
        if(!set.contains(2)){
            System.out.println("we deleted 2");
        }
        

        // Iterator
        Iterator<Integer> it = set.iterator();


        while(it.hasNext()){
            System.out.println(it.next());
        }
    }
}


HashSet<Integer> set = new HashSet<Integer>();