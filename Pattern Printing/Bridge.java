import java.util.Scanner;
public class Bridge {
  public static void main(String args[])  
  {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the Number of Rows : ");
    int a = sc.nextInt();
    for(int i = 1; i <= a; i++)
    {
        for(int j = a; j>= i; j--)
        {
            System.out.print("*");
        }
        for(int j = 1; j<=(2*i)-2;j++)
        {
            System.out.print(" ");
        }
        for(int j = a;j>=i;j--)
        {
            System.out.print("*");
        }
        System.out.println();
    }
  }
}
