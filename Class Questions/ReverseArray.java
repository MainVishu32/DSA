public class ReverseArray {
    public static void main(String[] args)

    {
        int[] arr = {32,56,78,1,90};
        int i = 0,j= arr.length-1;
        while(i < j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            
            i++;
            j--;
        }
        for(int p : arr)
        {
            System.out.print(p+" ");
        }
    }
}
