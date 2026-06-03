import java.util.Scanner;

public class FlippedAlphaTriangle {
       public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number of Rows for Flipped Triangle : ");
        int a = sc.nextInt();
        for(int i = a;i>= 1; i-- )
        {
            for(int j = 1; j<=i;j++)
            {
                System.out.print((char)(j+96)+" ");
            }
            System.out.println();
        }
    }
}
