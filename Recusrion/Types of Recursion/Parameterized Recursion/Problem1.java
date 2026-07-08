// Sum of N numbers using recursion
public class Problem1{
    public static void Sumi(int i,int sum){
        if(i<1)
        {
            System.out.println(sum);
            return;
        }
        Sumi(i-1,sum+i);
    }
    public static void main(String args[])
    {
        int n = 5;
        Sumi(n,0);
    }
}