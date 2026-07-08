// Swapping the Array using Functional Recursion 
// This Example is of One Pointer Variable
public class Problem4 {
    public static void F(int[]a, int i, int j){
        if(i >= j/2) return;
        int temp = a[i];
        a[i] = a[j-i-1];
        a[j-i-1] = temp;
        F(a,i+1,j);
    }
    public static void main(String args[])
    {
         int[] arr = {3,1,6,5,8,9};
        int n = arr.length;
        F(arr,0,n);
        for(int m=0; m<n;m++) {
           System.out.print(arr[m]+" ");
        }
    }
}
