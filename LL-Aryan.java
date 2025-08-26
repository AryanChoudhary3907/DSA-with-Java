
public class LL {
    
    static class node{
        int data;
        node next;

        node(int data){
            this.data = data;
            this.next = null;
        }

    }
    static node head;
    static int size=0;

    static void prinntlist(){
        node temp = head;

        System.out.print("[");
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        System.out.print("]");
    }

    static void addfirst(int data){
        node temp = new node(data);

        temp.next = head;
        head =temp;
        size++;
    }

    static void addlast(int data){
        node temp = new node(data);

        size++;
         temp.next = null;
        if(head==null){
            head= temp;
            
            return;
        }
       
        node traverse = head;

        while(traverse.next != null){
            traverse =traverse.next;

        }
            traverse.next = temp;
    }


    
    static void delete(int key){

        node previous = null ;
        node temp = head;
        size--;
        if(temp != null && temp.data ==key){
            head = temp.next;
            return;
        }
        while(temp!=null && temp.data !=key){
            previous = temp;
          temp =temp.next;
        }
        if(temp == null){
            return;
        }
        previous.next=temp.next;
        
    }

    static boolean search(int key){
        node temp =head;
        
        while(temp!=null && temp.data!=key){
            temp=temp.next;
        }
        if(temp==null){
            return false;
        }
        else{
            return true;
        }


    }


    public static int getsize(){
        return size;
    }

    public static void reverse(){
        if(head == null || head.next==null){
            return;
        }

        node PreviousNode = head;
        node CurentNode = head.next;
        
        while(CurentNode != null){
            //work
            node NextNode = CurentNode.next;
            CurentNode.next =PreviousNode;

            //update Nodes
            PreviousNode = CurentNode;
            CurentNode = NextNode;

        }
        head.next = null;
        head = PreviousNode;

    }

    public static node reverserecursive (node Head){

        if(Head == null || Head.next == null){
            return Head;
        }

        node newhead = reverserecursive(Head.next);
        Head.next.next = Head;
        Head.next = null;

        return newhead;

    } 


    public static void main(String[] args) {
        
        addfirst(2);
        addfirst(1);
        addfirst(0);
        addlast(3);
        prinntlist();
        
        System.out.println();
        System.out.println("Size ="+getsize());
        delete(2);
        prinntlist();
       System.out.println();
       System.out.println("Search is "+search(3));
        System.out.println("Size ="+getsize());
        reverse();
        head = reverserecursive(head);
        prinntlist();

    }

}
