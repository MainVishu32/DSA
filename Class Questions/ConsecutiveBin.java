public class ConsecutiveBin {
    public static void main(String [] args)
    {
        int[] arr = {1,0,0,0,1,0,1,1,1,0,1,1,1,1,0};
        int count = 0;
        int max = 0;
        for(int i = 0 ;i < arr.length-1;i++)
        {
            if(arr[i] == 1)
            {
                count++;
                max = Math.max(count,max);

            }
            else{
                count = 0;
            }
        }
        System.out.print(max);
    } 
}
