public class BubbleSort {
    public static void Sort(int arr[]){
        for(int i = 0 ; i < arr.length-1 ; i++){
            for(int j = 0 ; j < arr.length - 1 - i ; j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
    }
}

    public static void PrintArray(int arr[]) {
         System.out.print("Array After Sorting : ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }


    public static void main(String[] args) {
        int arr[] = {3 , 5 , 2 , 1 , 4};
        System.out.print("Array Before Sorting : ");
        for(int i = 0 ; i < arr.length ; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        Sort(arr);
        PrintArray(arr);
    }
}
