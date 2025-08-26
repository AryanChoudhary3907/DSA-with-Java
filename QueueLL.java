public class QueueLL {
    static class node{
        int data;
        node next;
        public node(int data){
            this.data=data;
            this.next = null;
        }

    }

    static node head=null;
    
    public static boolean isEmpty(){
        return head==null;
    }
    
    public static void push(int data){

        node temp = new node(data);
        temp.next=null;
        if(isEmpty()){
            head=temp;
            return;
        }
        
            node traverse=head;
            while(traverse.next!=null){
                traverse=traverse.next;
            }
             traverse.next=temp;
    }

   public static void pop(){
    head=head.next;
   }

   public static int peek(){
    return head.data;
   }

   public static void main(String[] args) {
    
    push(1);
    push(2);
    push(3);

    while(!isEmpty()){
        System.out.println(peek());
        pop();
    }
   }
}