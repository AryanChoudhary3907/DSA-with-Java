import java.util.Scanner;

public class QueueA {
   public static int a[] = new int[10];
    public static int front=-1;
    public static int rear =-1;

    public static void add(){
        if(rear>=9){
            System.out.println("Queue is full");
            return;
        }
        if(front==-1){
            front++;
        }
        rear++;
        int data;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the data: ");
        data = sc.nextInt();
        a[rear]=data;

    }

    public static void remove(){
        if(rear==-1){
            System.out.println("\nQueue is empty\n");
            return;
        }
        if(rear==front+1 || rear==front){
            front=rear=-1;
        }
       front++;
    }

    public static  void display(){
        if(rear==-1){
            System.out.println("\nQueue is empty\n");
            return;
        }
        System.out.println("Queue");
        for(int i =front; i<=rear ;i++){
            System.out.println(a[i]);
        }
        System.out.println();
    }

    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        System.out.println("Queue");
        int choice;

        do{

            System.out.println(" Menu\n 1.Add\n 2.Remove\n 3.display\n");
            System.out.print("Enter Your Choice :");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    add();
                    break;
                case 2:
                    remove();
                    break;
                case 3:
                    display();
                    break;
                
                default:
                System.out.println("Invalid Choice!");
                    
            }
            
        }while(choice<4);
    }
}
