import java.util.Scanner;

public class CircularQueue {
   static int front =-1;
   static int rear = -1;
   static int a[] = new int[10];

   public static void insert(){
    if((rear+1)%10 ==front){
        System.out.println("QUEUE IS FULL!");
        return;
    }
    Scanner sc = new Scanner(System.in);
    if(front == -1){
        front=0;
    }
    rear = (rear+1)%10;
    System.out.print("Enter the Data =");
    a[rear] = sc.nextInt();
   }

   public static void pop(){
    if(front==-1 || rear==-1){
        System.out.println("QUEUE IS EMPTY!");
        return;
    }
    if(front == rear){
        front=rear=-1;
        return;
    }
    if(front==9){
        front=0;
        return;
    }
    front++;
   }
 
   public static void display(){
    if(front==-1){
        System.out.println("QUEUE IS EMPTY!");
        return;
    }
    int i=front;
    do{
        System.out.println(a[i]);
       i = (i+1)%10;
    }while(i!=(rear+1)%10);
   }
    public static void main(String[] args) {
        System.out.println(" CIRCULAR QUEUE\n");
        Scanner sc = new Scanner(System.in);
        int choice;
       do{
       System.out.println("MENU\n");
       System.out.println("1.Add \n2.Remove \n3.Display\n");
       System.out.print("Enter your choice :");
         choice = sc.nextInt();
       
       switch(choice){
           case 1: insert();
           break;
           case 2: pop();
           break;
           case 3: display();
           break;
           default : System.out.println("Invalid Choice!");
       }
     
   } while( choice < 4);
       
    }
}
