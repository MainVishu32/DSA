import java.util.Scanner;
public class FlippedTriangle {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number of Rows for Flipped Triangle : ");
        int a = sc.nextInt();
        for(int i = a;i>= 1; i-- )
        {
            for(int j = i; j>=1;j--)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

}
