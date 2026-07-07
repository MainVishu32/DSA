// Printing from N to 1 using Recusrion
import java.util.Scanner;
public class Problem3 {
    public static void Repeat(int i, int no1){
        if(i<1){
            return;
        }
        System.out.println(i);
        Repeat(i-1,no1);
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Starting Number : ");
        int n = sc.nextInt();
        Repeat(n,n);
    }
}
