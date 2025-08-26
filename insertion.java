public class insertion {
    
    public static void main(String[] args) {
        
    
    int a[]={7,1,18,13,2};
    int n=a.length;

    for(int i=1;i<n;i++){
        int j=i-1;
        int key=a[i];
        while(j>=0 && key<a[j]){
            a[j+1]=a[j];
            j--;
        }
        a[j+1]=key;
    }

    for(int i=0;i<n;i++){
        System.out.print(a[i]+" ");
    }
}
}