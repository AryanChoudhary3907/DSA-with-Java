public class selection {

    public static void main(String[] args) {
        
    
    int a[]={7,8,1,2,3};
  int n= a.length;
    for(int i=0;i<n-1;i++){
     int small=i;
        for(int j=i+1;j<n;j++){
            if (a[small]>a[j]) {
                small=j;
            }
        }
        int temp=a[small];
        a[small]=a[i];
        a[i]=temp;
    }



    for(int i=0;i<n;i++){
        System.out.print(a[i]+" ");
    }
}
}
