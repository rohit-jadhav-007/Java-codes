class QSPractice{

    public static void quicksort(int arr[], int low, int high){
        if(low<high){
            int pivotIndex = partition(arr, low, high);

            quicksort(arr, low, pivotIndex-1);
            quicksort(arr, pivotIndex+1, high);
        }
    }

    public static int partition(int arr[], int low, int high){
        
        int pivot = arr[high];
        int i = low-1;
        
        for(int j = low; j<high; j++){
            if(arr[j]<pivot){
                i++;
                swap(arr, i, j);
            }
        }
        i++;
        swap(arr, i, high);
        return i;
    }

    public static void swap(int arr[], int index1, int index2){
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }

    public static void main(String arg[]){
        int arr[] = {9,8,7,6,5,4,3,2,1,0};
        int n = arr.length;
        System.out.print("Before Sorting : ");
        for(int i = 0; i<n; i++){
            System.out.print(arr[i] + " ");
        }
        quicksort(arr, 0, n-1);
        System.out.println();
        System.out.print("After Sorting : ");
        for(int i = 0; i<n; i++){
            System.out.print(arr[i] + " ");
        }
    }
}