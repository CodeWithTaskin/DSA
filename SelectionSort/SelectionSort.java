public class SelectionSort {
    public static int[] selectionSort(int[] arr) {
        for (int idx = 0; idx < arr.length; idx++) {
            for (int itm = 0; itm < arr.length; itm++) {
                if (arr[idx] < arr[itm]) {
                    int temp = arr[idx];
                    arr[idx] = arr[itm];
                    arr[itm] = temp;
                }
            }
        }
        return arr;
    }
    public static void main(String[] args) {
        int[] myArr = { 1, 6, 8, 1, 2 };
        int[] arr = selectionSort(myArr);
        System.out.print(java.util.Arrays.toString(arr));
    }
}
