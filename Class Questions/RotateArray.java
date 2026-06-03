import java.util.Scanner;
public class RotateArray {
    public static void main(String [] argfs)
    {
        Scanner sc = new Scanner(System.in);
        int[] arr = { 3,4,7,1,23,14,67,98,122};
        System.out.print("Enter the Number of Diffrence : ");
        int d = sc.nextInt();
        d = d % arr.length;
        reverse (arr,0,d-1);
        reverse(arr,d,arr.length-1);
        reverse(arr,0,arr.length-1);
        for(int i : arr)
        {
            System.out.print(i+" ");
        }
    
    }
    public static void reverse(int[] arr1,int start,int end)
    {
        while(start< end)
        {
            int temp = arr1[start];
            arr1[start] = arr1[end];
            arr1[end] = temp;
            start++;
            end--;
        }
    }
}
