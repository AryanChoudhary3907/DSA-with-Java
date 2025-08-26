import java.util.HashSet;
import java.util.Iterator;

public class Hashing {
    
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();
        //Add
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(1);
        //deletion
     set.remove(2);
          //Print
        System.out.println(set);
        // Size
        System.out.println(set.size());
        //Searching -> contains

        if(set.contains(1)){
            System.out.println("Yes ");
        } 
        //
        if(!set.contains(4)){
            System.out.println("No");
        }
        //Iterator
        Iterator it = set.iterator();
       
        //hasNext , next
         //hasnext is use to check the Hashset is empty or not!
         // next is use to point the next element!
        while (it.hasNext()) {
            System.out.println(it.next());
        }


    }
}
