import java.util.Scanner;
public class Cross {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Rows to be covered : ");
        int a = sc.nextInt();
        for(int i = 1 ; i <= a ; i++)
        {
            for(int j = 1 ; j <=a; j++)
            {
                if(j == i | j == (a-(i-1))){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }

            }

            System.out.println();
        }
    }
}
