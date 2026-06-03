import java.util.Scanner;
public class FlippedNumberTriangle {
     public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number of Rows for Flipped Triangle : ");
        int a = sc.nextInt();
        for(int i = a;i>= 1; i-- )
        {
            for(int j = 1; j<=i;j++)
            {
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}
