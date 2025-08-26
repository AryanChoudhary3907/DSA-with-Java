import java.util.Scanner;

public class PQueue {
    static class node{
   int data,priority;
   node next;
       public node(int priority,int data){
        this.priority=priority;
        this.data = data;
        this.next=null;
       }
    }

    static node head =null;

    public static boolean isEmpty(){
        return head==null;
    }

    public static void insert(){
         Scanner sc = new Scanner(System.in);
        int n,p;
        
        System.out.print("Enter the Priority: ");
        p=sc.nextInt();
        System.out.print("Enter the data: ");
        n=sc.nextInt(); 
        node new1 = new node(p, n);
        new1.priority=p;
        new1.data = n;
        new1.next = null;
        if(head==null || new1.priority<head.priority){
            new1.next=head;
            head=new1;
            return;
        }
     
        node temp = head;
        while(temp.next!=null && temp.next.priority<p){
            temp=temp.next;
        }
        //update and work
       // new1.next = temp.next;
        temp.next = new1;

    }

    public static void display(){

        if(isEmpty()){
            System.out.println("Queue is Empty!");
            return;
        }
        node temp= head;
        while(temp!=null){
            System.out.println(temp.priority+". "+temp.data);
            temp=temp.next;
        }
    }

    public static void main(String[] args) {
        System.out.println("Priority Queue");
        Scanner sc = new Scanner(System.in);
        int choice;
        do{

            System.out.println("Menu");
            System.out.println(" 1.insert \n 2.display \n 3.exit");
            System.out.println("Enter your choice : ");
            choice=sc.nextInt();

          switch (choice) {
        case 1:insert();
                 break;
        case 2:display();
                break;
        default : System.out.println("Invalid choice!");
        }
    }while(choice!=3);
    }
}
