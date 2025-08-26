public class Mergesort {
    
   public static void divide(int a[],int si,int ei){

    if(si>=ei){
        return;
    }

    int mid = si+(ei-si)/2;
    divide(a, si, mid);
    divide(a, mid+1, ei);
   conquer(a, si, mid, ei);

    }


    public static void conquer(int a [], int si , int mid ,int ei){

        int merge[] = new int[ei-si+1];
        int idx1 = si;
        int idx2 = mid+1;
        int mi = 0;

        while(idx1<=mid && idx2<=ei){
            if(a[idx1] <= a[idx2]){

                merge[mi++] = a[idx1++];
            }
            else{
                merge[mi++] = a[idx2++];
            }
        }

        while (idx1<=mid) {
            merge[mi++] = a[idx1++];
        }

        while (idx2<=ei) {
            merge[mi++] = a[idx2++];
        }

        for(int i=0,j=si;i<merge.length;i++,j++){
            a[j]=merge[i];
        }
    }

    public static void main(String[] args) {
        int a[] = {7,8,1,4,2,5,3,6,9,4};
        int n =a.length;

        divide(a,0,n-1);

        for(int e:a){
            System.out.print(e+"    ");
        }
    }
}
