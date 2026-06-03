import java.util.Scanner;

public class VertiFlipAlphaTri {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number of Rows: ");
        int a = sc.nextInt();
        for(int i =1; i<= a; i++)
        {
            for(int j =1 ; j<=(a-i); j++)
            {
                System.out.print(" ");
            }
            for(int j=1; j <= i ; j++)
            {
                System.out.print((char)(64+i));
            }
            System.out.println();
        }
    }
}
