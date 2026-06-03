public class SegregateBinary {
   public static void main(String [] args){
    int[] arr = {1,0,0,0,1,0,1,1,1,0,1,1,1,1,0};
    int noz = 0;
    int noo = 0;
    for(int i =0; i < arr.length;i++){
        if(arr[i] == 0) noz++;
        else noo++;
    }
    System.out.println(noz);
    int[] arr1 = new int[arr.length];
   for(int i = 0 ; i< noz; i++)
   {
    arr1[i] = 0;
   }
   for(int i = noz ; i< arr.length; i++)
   {
    arr1[i] = 1;
   }
   for(int i : arr1)
   {
    System.out.print(i+" ");
   }
   }
}
