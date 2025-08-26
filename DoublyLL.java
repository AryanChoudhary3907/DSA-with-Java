
class Node{
    public int data;
   public Node previous;
   public Node next;

   public Node(int data){
    this.data =  data;
    this.next = null;
    this.previous = null;

   }
}



public class DoublyLL {
    static Node head= null;
static Node last =  null;

public static boolean isEmpty(){
    return head==null;
}    


    public static void printlist(){
    if(isEmpty()){
        System.out.println("List is Empty");
        return;
    }
    Node temp = head;
    while(temp!=null){
        System.out.print(temp.data+"->");
        temp = temp.next;
    }
    System.out.println("Null");
}

    public static void reverselist(){
        if(isEmpty()){
            System.out.println("List is Empty");
            return;
        }
        Node temp = last;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.previous;
        }
        System.out.println("Null");
    }

public static void addfirst(int data){
    Node temp = new Node(data);

    if(isEmpty()){
        last = temp;
    }
    else{
        head.previous = temp;
    }
    temp.next = head;
    head=temp;
}

public static void addlast (int data){
Node temp = new Node(data);
temp.next =null;
    if(isEmpty()){
        last = temp;
    }
    else{
    last.next=temp;
    temp.previous=last;
    }
    last=temp;
}

public static void delete(int key){
    if(isEmpty()){
        System.out.println("List is empty");
        return;
    }
    if(key==head.data){

        head=head.next;
        head.previous=null;
        return;
    }
    if(key == last.data){
        last=last.previous;
        last.next=null;
        return;
    }
    Node temp = head;
    
    while(temp.data!=key){
        temp=temp.next;
    }
    temp.previous.next=temp.next;
    temp.next.previous=temp.previous;
}

public static void deletefirst(){
    if(isEmpty()){
        System.out.println("List is empty");
        return;
    }

    head=head.next;
    head.previous=null;
}

public static void deletelast(){
     if(isEmpty()){
        System.out.println("List is empty");
        return;
    }
    last=last.previous;
    last.next=null;
}

public static void main(String[] args) {
    System.out.println("Doubly Linked List : ");
    addfirst(3);
    addfirst(2);
    addfirst(1);
    addfirst(0);
    addlast(4);
    printlist();
    reverselist();
    //delete(2);
   
    deletelast();
     printlist();
}
}
