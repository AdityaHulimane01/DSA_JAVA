// Sort the Array in Descending order with Selection sort
public class Assignment_2 {
     public static void Sorter(int arr[]){
      for(int i = 0 ; i < arr.length-1 ; i++){
        int minPos = i;
        for(int j = i + 1 ; j < arr.length ; j++){
            if(arr[minPos] < arr[j]){   // Logic changer Line
               minPos = j;
            }
           }
            int temp = arr[minPos];
              arr[minPos] = arr[i];
              arr[i] = temp;
      }

      for(int i = 0 ; i < arr.length ; i++){
        System.out.print(arr[i] + " ");
      }
    }
    public static void main(String[] args) {
        int arr[] = {3, 6, 2, 1, 8, 7, 4, 5, 3};
        Sorter(arr);
    }
}
