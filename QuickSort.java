class QuickSort{

    public static void quickSort(int arr[], int low, int high){
        if(low<high){
            int pivotIndex = partition(arr, low, high);

            quickSort(arr, low, pivotIndex -1);
            quickSort(arr, pivotIndex +1, high);
        }
    }

    public static int partition(int arr[], int low, int high){
        int pivot = arr[high];
        int i = low-1;

        for(int j = low; j<high; j++){
            if(arr[j]<pivot){
                i++;
                //swap(arr, i, j);
                int temp  = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        i++;
        //swap(arr, i, high);
        int temp  = arr[i];
        arr[i] = arr[high];
        arr[high] = temp;
        return i;
    }

    public static void swap(int arr[], int index1, int index2){
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }
    public static void main(String args[]){
        int arr[] = {6,3,9,5,2,8};
        int n = arr.length;
        System.out.print("Before Sorting : ");
        for(int i = 0; i<n;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        quickSort(arr, 0, n-1);

        System.out.print("After Sorting : ");
        for(int i = 0; i<n;i++){
            System.out.print(arr[i] + " ");
        }
    }
}