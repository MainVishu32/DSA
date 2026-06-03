import java.util.Scanner;
public class ProductOfEle {
    public static void main(String[] args) {
        {
            Scanner sc = new Scanner (System.in);
            int[] arr = new int[5];
            for(int i= 0 ; i < arr.length; i++)
            {
                arr[i] = sc.nextInt();

            }
            int mul = 1;
            for(int i = 0 ; i < arr.length; i++)
            {
                mul *= arr[i];
            }
            System.out.print(mul);

        }
    }
}
