public class Quick {
     
    public static void quicksort(int a[],int low,int high){
        if ( low < high ){

            int pi = partition(a,low,high);

            quicksort(a, low, pi-1);
            quicksort(a, pi+1, high);
        }
    }


    public static int partition(int a[] , int low, int high){
        int pivot = a[high];

        int i = low - 1;

        for(int j = low ; j<high ; j++){

            if(a[j] < pivot){
                i++;
                int temp = a[j];
                a[j] = a[i];
                a[i] = temp;
            }
           
        }
         i++;
            int temp = a[i];
            a[i] = a[high];
            a[high] =temp;

            return i;
    }


    public static void main(String[] args) {
        int a[] = {7,8,4,3,1,2};

        quicksort(a,0,a.length-1);


        for(int i =0;i<a.length ; i++ ){
            System.out.print(a[i] +" ");
        }
    }
}
