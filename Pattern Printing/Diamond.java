import java.util.Scanner;
public class Diamond {
    @SuppressWarnings("empty-statement")
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number of Rows : ");
        int a = sc.nextInt();
        for(int i =1 ; i <= a; i++){
            for(int j = 1; j<= (a-i);j++)
            {
                System.out.print(" ");

            }
            for(int j = 1; j<=2*i-1;j++ )
            {
                System.out.print("*");
            }
            System.out.println();
            }
            for(int q=a-1; q >=1;q--)
            {
                 for(int j = 1; j<= (a-q);j++)
            {
                System.out.print(" ");

            }
            for(int j = 1; j<=2*q-1;j++ )
            {
                System.out.print("*");
            }
            System.out.println();
            }
    }
}
