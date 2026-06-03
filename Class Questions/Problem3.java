// Print the Second highest Element of Array

public class Problem3 {
    public static void main(String args[])
        {
            int[] arr = {54,85,3,44,21};
            int max = arr[0];
            for(int i = 0 ; i < arr.length; i++)
            {
                if(max<arr[i]){
                    max = arr[i];
                }
            }
            System.out.println(max);
            int m = arr[0];
            for(int j = 0 ; j < arr.length; j++)
            {
                if(m < arr[j] && (arr[j] != max))
                {
                    m = arr[j];
                }

            }
            System.out.println(m);
        }
    
}
