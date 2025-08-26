import java.util.Scanner;

public class stackA {
    static int top=-1;
    static int a[]=new int[10];


    public static void Push(){
     
        if(top>=9){
            System.out.println("\nStack is Full\n");
            return;
        }
       top++;
       int data;
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter the data :");
       data = sc.nextInt();
       a[top]=data;

    }

    public static void Pop(){
    if(top==-1){
        System.out.println("\nStack is empty!\n");
        return;
    }

    top=top-1;
    }

    public static void Peek(){
        if(top==-1){
        System.out.println("\nStack is empty!\n");
        return;
    }

    System.out.println("\n"+a[top]+"\n");
    }
    
    public static void display(){
     if(top==-1){
        System.out.println("\nStack is empty!\n");
        return;
     }
      System.out.println("Stack");
     for(int i=top;i>-1;i--){
       System.out.println(a[i]);
     
    }
    System.out.println();
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Stack");
        int choice;

        do{

            System.out.println(" Menu\n 1.Push\n 2.Pop\n 3.display\n 4.Peek");
            System.out.print("Enter Your Choice :");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    Push();
                    break;
                case 2:
                    Pop();
                    break;
                case 3:
                    display();
                    break;
                case 4:
                    Peek();
                    break;
                default:
                System.out.println("Invalid Choice!");
                    
            }
            
        }while(choice<5);
    }
}
