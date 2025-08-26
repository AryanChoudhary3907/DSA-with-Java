import java.util.Scanner;

public class sorting {

public static void Bubble(int a[] , int size){
    System.out.println("You choose Bubble Sort");

    for(int i=1 ; i<size-1 ; i++){
   
        for(int j =0 ; j<size-i ; j++){
            if( a[j] > a[j+1] ){
                int temp = a[j];
                a[j] = a[j+1];
                a[j+1] =  temp;
            }
        }
    }

    for(int i=0; i<size ; i++){
        System.out.print(a[i]+" ");
    }

}


public static void selection(int a[] , int size){

    System.out.println("You choose Selection Sort");
    for(int i=0 ; i<size-1 ; i++){
       int small = i;

       for(int j=i+1 ; j<size ; j++){

        if(a[small] > a[j]){
            small = j;
        }
       }
       int temp = a[i];
       a[i] = a[small];
       a[ small] = temp;
    }
     for(int i=0;i<size ; i++){
        System.out.print(a[i]+" ");
    }
}


 public static void insertion(int a[] , int size){
    System.out.println("You choose Insertion Sort");
    for(int i=1;i<size;i++){
        int j=i-1;
        int key = a[i];

        while(j>=0 && key<a[j]){
            a[j+1] = a[j];
            j--;
        }
        a[j+1] = key;
    }
    for (int i=0 ; i<size ; i++) {
        System.out.print(a[i]+" ");
    }
 }


    public static void main(String[] args) {
        int a[]  = {7,9,5,6,8,4,3,1,2};
        int size = a.length;
        for (int i : a) {
            System.out.print(i+" ");
        }
        System.out.println();
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter the choice for sorting type:");
            System.out.println("1.Bubble \n2.Selection \n3.insertion ");
             int choice = sc.nextInt();

            switch (choice) {
               case 1: Bubble(a,size); break;

               case 2 : selection(a,size); break;

               case 3 : insertion(a,size); break;

               default : System.out.println("Invalid choice");
              
            }
        }
    }
}
