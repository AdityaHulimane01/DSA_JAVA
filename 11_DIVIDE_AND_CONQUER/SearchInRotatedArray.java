

public class SearchInRotatedArray {
    public static int Search(int arr[], int target, int si, int ei) {
        if (si > ei) {
            return -1;
        }

        int mid = si + (ei - si) / 2;

        if (arr[mid] == target)            // Best case Scenario
            return mid;               

        if (arr[si] <= arr[mid]) {                   // Main Case 1

            if (arr[si] <= target && target <= arr[mid]) {           // case 1(A)
                return Search(arr, target, si, mid - 1);
            }

            else {
                return Search(arr, target, mid + 1, ei);               // case 1(B)
            }
        }


        else {                                                       // Main case 2
            if (arr[mid] <= target && target <= arr[ei]) {            // case 2(A)
                return Search(arr, target, mid + 1, ei);
            }

            else {
                return Search(arr, target, si , mid - 1);                 // case 2(B)
            }
        }

    }

    public static void main(String[] args) {
        int arr[] = { 4, 5, 6, 7, 0, 1, 2 };
        int tarIdx = Search(arr, 5, 0, arr.length-1);
        System.out.println(tarIdx);
    }
}
