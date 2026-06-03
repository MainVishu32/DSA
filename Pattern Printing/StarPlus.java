import java.util.Scanner;
public class StarPlus {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Size : ");
        int a = sc.nextInt();
        for(int i = 1; i <= a; i++)
        {
            for(int j = 1; j <= a ; j++)
            {
                if(j== (1+a)/2 | i == (1+a)/2){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
           
            
            System.out.println();
        }

    }
}
