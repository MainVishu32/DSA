// Printing linearly from 1 to N using (BACKTRACKING)
import java.util.Scanner;
public class Problem4 {
     public static void Repeat(int i, int no)
        {
            if(i<1)
            {
                return;
            }
            Repeat(i-1,no);
            System.out.println(i);
        }
    public static void main(String args[])
    {
       
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number till have to Print : ");
        int a = sc.nextInt();
        Repeat(a,a);

    }
}
