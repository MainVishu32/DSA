// Finding sum of n numbers using functional recursion

public class Problem1{
    public static int Sumi(int i)
    {
        if(i<1)
        {
            return 0;
        }
        return i + Sumi(i-1);
    }
    public static void main(String args[])
    {
        int n = 5;
        System.out.println(Sumi(n));
    }
}