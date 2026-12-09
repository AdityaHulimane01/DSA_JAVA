// Sort the array in descending order with bubble sorting
public class Assignment_1{
    public static void Sorter(int arr[]){
      for(int i = 0 ; i < arr.length ; i++){
        for(int j = i + 1 ; j < arr.length ; j++){
            if(arr[i] < arr[j]){       // Logic changer Line
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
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