// Printing Linearly from 1 to n
import java.util.Scanner;
public class Problem2 {
    public static void Repeat(int i , int no ){
        if(i>no){
            return;
        }
        System.out.println(i);
        Repeat(i+1,no);
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number till you want to print : ");
        int n = sc.nextInt();
        Repeat(1,n);

    }
}