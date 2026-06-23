package Recursion;

public class BSresurssion {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        System.out.println(binarySearch(arr, 6, 0, arr.length - 1));
    }

    static int binarySearch(int[] arr, int target, int l, int r) {
        if (l > r) {
            return -1;
        }
        int m = l+(r-l) / 2;
        if (arr[m] == target) {
            return m;
        }
        if (arr[m] > target) {
            return binarySearch(arr, target, l, m - 1);
        }
        return binarySearch(arr, target, m + 1, r);
    }
}
