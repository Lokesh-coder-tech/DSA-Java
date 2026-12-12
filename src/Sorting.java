public class Sorting {

    static void bubbleSort(int[] arr){
        int n = arr.length;
        for(int i=0; i<n-1; i++){
            for(int j=0; j<n-1-i; j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }

    static void selectionSort(int[] arr){
        for(int i=0; i<arr.length-1; i++){

            int minValue = i;

            for(int j=i+1; j< arr.length; j++){
                if(arr[j] < arr[minValue]){
                    minValue = j;
                }
            }                         //TC=O(n^2), SC=O(1)
            int temp = arr[i];
            arr[i] = arr[minValue];
            arr[minValue] = temp;
        }
    }

    static void insertionSort(int[] arr){
        for(int i=1; i< arr.length; i++){
            int key = arr[i];
            int j = i-1;

            while(j>=0 && arr[j] > key){
                arr[j+1] = arr[j];
                j--;
            }                             //TC=O(n^2) SC=O(1)
            arr[j+1] = key;
        }
    }

    static int partition(int[] arr, int low, int high){
        int pivot = arr[high];
        int i = low - 1;

        for(int j=low; j<high; j++){
            if(arr[j] < pivot){
                i++;

                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i+1];
        arr[i+1] = arr[high];
        arr[high] = temp;

        return i+1;
    }

    static void quickSort(int[] arr, int low, int high){
        if(low < high){
            int pivotIndex = partition(arr, low, high);
            quickSort(arr, low, pivotIndex-1);
            quickSort(arr, pivotIndex+1, high);
        }
    }

    public static void main(String[] args) {
//     int[] arr = {5, 3, 8, 1, 2};
//     bubbleSort(arr);
//     System.out.print("[");
//     for(int i=0; i< arr.length; i++){
//         System.out.print(arr[i] + ",");
//     }
//     System.out.print("]");

//        selectionSort(arr);
//        for(int i=0; i< arr.length; i++){
//            System.out.print(arr[i] + ", ");
//        }

//        insertionSort(arr);
//        for(int i=0; i< arr.length; i++){
//            System.out.print(arr[i] + ", ");
//        }

        int[] arr = {8, 3, 6, 1, 2};
        quickSort(arr, 0, arr.length-1);
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + ", ");
        }
    }
}
