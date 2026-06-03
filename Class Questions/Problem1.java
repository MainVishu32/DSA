// Multiply odd indexed elements by 2 and add 10 to even indexed elements

import java.util.Scanner;
public class Problem1 {
    public static void main(String args[])
        {
            Scanner sc = new Scanner(System.in);
            int[] arr = new int[5];
            for(int i = 0; i < arr.length; i++)
            {
            arr[i] = sc.nextInt();
            }
            for(int i = 0 ; i < arr.length ; i++)
            {
                if(i % 2 == 1) arr[i] *=2;
                else arr[i] +=10;
            }
            for(int i = 0 ; i < arr.length; i++)
            {
                System.out.print(arr[i]+ " ");
            }

        }
    
}
