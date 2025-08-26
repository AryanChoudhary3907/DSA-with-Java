


class Bubble{
    public static void main(String[] args) {
        
    
    int a[]={7,8,1,2,3,6,4,5};

    int n=a.length;

    System.out.println("Ascending order");
    for(int i=1;i<n-1;i++){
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