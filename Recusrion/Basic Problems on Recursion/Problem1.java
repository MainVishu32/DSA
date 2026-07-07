// Printing the name for 5 times using Recusrion
import java.util.Scanner;
public class Problem1{
    public static void Repeat(int i,int ni,String sa){
        if(i>ni){
            return;
        }
        System.out.println(sa);
        Repeat(i+1, ni,sa);
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many number of time : ");
        int n = sc.nextInt();
        String s = "Vishal";
        Repeat(1,n,s);
        sc.close();
    }
}