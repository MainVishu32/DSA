// Swapping the Array using Functional Recursion 
// This Example is of Two Pointer Variable
public class Problem3 {
    public static void Rev(int[] a,int i,int j)
    {
        if(i>= j) return;
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
        Rev(a,i+1,j-1);
    }
    public static void main(String args[])
    {
        int[] arr = {3,1,6,5,8,9};
        int n = arr.length;
        Rev(arr,0,n-1);
        for(int m=0; m<n;m++) {
           System.out.print(arr[m]+" ");
        }
    }
}
