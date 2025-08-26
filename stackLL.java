public class stackLL {
    static class node{
        int data;
        node next;
     
      node(int data){
        this.data=data;
        this.next = null;
      }
    }

    static node top=null;

    static void push(int data){

        node temp = new node(data);
        temp.next=top;
        top=temp;
    }

    static void pop(){
        top=top.next;
    }

    static int peek(){
        return top.data;
    }

    static boolean isEmpty(){
        return top==null;
    }
   


    public static void main(String[] args) {
        push(1);
        push(2);
        push(3);

        push(4);

        while(!isEmpty()){
            System.out.println(peek());
            pop();
        }
    }
}
