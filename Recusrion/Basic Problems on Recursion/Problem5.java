//Printing from N to 1 using (BACKTRACKING)
import java.util.Scanner;
public class Problem5 {
    public static void Repeat(int i, int n)
    {
        if(i>n){
            return;
        }
        Repeat(i+1,n);
        System.out.println(i);
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number till you want to Print : ");
        int a = sc.nextInt();
        Repeat(1,a);
    }
}
