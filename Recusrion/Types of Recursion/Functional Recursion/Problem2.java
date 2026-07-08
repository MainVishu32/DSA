// Finding Factorial of a given number using Functional Recursion
public class Problem2 {
    public static int F(int i)
    {
        if(i<1) return 1;
        return i * F(i-1);
    }
    public static void main(String args[])
    {
        int n = 5;
        System.out.println(F(n));
    }
}
