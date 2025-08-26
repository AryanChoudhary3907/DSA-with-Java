import java.util.LinkedList;

public class LLCF {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        // add is also addlast
        list.add(2);
        list.add( 5);
        list.add(4);
        //addfirst
        list.addFirst(1);
        list.addFirst(0);
        list.add(6);
        //printlist
        System.out.println(list);
        //size
        System.out.println("Size of the list = "+list.size());
        //delete using index
        list.remove(2);
        System.out.println(list);
        
    }


}
