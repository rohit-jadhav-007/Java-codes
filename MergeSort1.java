class MergeSort1{

    public static void divide(int arr[]){
        int inputLength = arr.length;

        if(inputLength<2){
            return;
        }

        int midIndex = inputLength/2;
        int leftHalf[] = new int[midIndex];
        int rightHalf[] = new int[inputLength - midIndex];

        for(int i = 0; i<midIndex; i++){
            leftHalf[i] = arr[i];
        }

        for(int i = midIndex; i<inputLength; i++){
            rightHalf[i-midIndex] = arr[i];
        }

        divide(leftHalf);
        divide(rightHalf);
        conquer(arr, leftHalf, rightHalf);

    }

    public static void conquer(int arr[], int leftHalf[], int rightHalf[]){
        int leftSize = leftHalf.length;
        int rightSize = rightHalf.length;

        int i = 0;// for incrementing left Array
        int j = 0;// for Incrementing right Array
        int k = 0;// for Incrementing original Array

        while(i < leftSize && j < rightSize){
            if(leftHalf[i] <= rightHalf[j]){
                arr[k] = leftHalf[i];
                i++;
            }else{
                arr[k] = rightHalf[j];
                j++;
            }
            k++;
        }

        while(i<leftSize){
            arr[k] = leftHalf[i];
            i++;
            k++;            
        }

        while(j<rightSize){
            arr[k] = rightHalf[j];
            j++;
            k++;            
        }
    }

    public static void main(String args[]){

        int arr[] = { 6, 3, 1, 5, 2, 8, 7};

        System.out.print("Before Sorting - ");
        for(int i = 0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }

        System.out.println();

        System.out.print("After Sorting - ");
        divide(arr);
        for(int i = 0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
    }
}