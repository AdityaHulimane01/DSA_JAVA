public class FindOccurencesOfKey {
    public static void FindOccurence(int n, int arr[], int key) {
        if (n == arr.length) {
            return;
        }
        if(arr[n] == key){
            System.out.print(n+" ");
        }
        FindOccurence(n+1 , arr , key);
    }

    public static void main(String[] args) {
        int arr[] = { 3, 2, 4, 5, 6, 2, 7, 2, 2 };
        FindOccurence(0, arr, 2);
    }
}
