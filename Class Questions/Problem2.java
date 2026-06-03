// Two sum


public class Problem2 {
    public static void main(String [] args)
    {
        int[] arr = {-1,4,3,6,8,3};
        for(int i = 0 ; i < arr.length; i++)
        {
            for(int j =i+1; j < arr.length;j++)
            {
                if(arr[i]+ arr[j] == 2){
                     System.out.print(arr[i]+ " "+ arr[j]);
                     return;
                }
                    
                
            }
        }
        System.out.print("Not Found");
    }
}
