import java.util.Scanner;
public class NumSqu {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Range of Numbers : ");
        int num = sc.nextInt();
        System.out.print("Enter the ros  : ");
        int num1 = sc.nextInt();
        for(int i = 1 ; i <= num; i++)
        {
            for(int j = 1; j <= num1; j++)
            {
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
    
}
