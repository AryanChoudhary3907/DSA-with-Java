


class Bubble{
    public static void main(String[] args) {
        
    
    int a[]={3 ,6 ,7,5, 2, 12, 9, 4, 11, 8, 10, 1};

    int n=a.length;

    System.out.println("Ascending order");
    for(int i=1;i<n;i++){
        for(int j=0;j<n-i;j++){
            if(a[j]>a[j+1]){
                int temp=a[j+1];
                a[j+1]=a[j];
                a[j]=temp;
            }
    

        }
    }
    for(int i=0;i<n;i++){
        System.out.print(a[i]+" ");
    }
}
}