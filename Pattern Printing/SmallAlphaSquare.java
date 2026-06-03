import java.util.Scanner;
public class SmallAlphaSquare {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number of Rows : ");
        int b = sc.nextInt();
        for(int i = 1; i<=b; i++)
        {
            for(int j = 1; j<=b;j++)
            {
                System.out.print((char)(96+j)+ " ");
            }
            System.out.println();
        }
    }

}
