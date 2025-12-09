class mergeSortPractice{
    
    public static void divide(int arr[]){
        int inputLength = arr.length;
        if(inputLength<2){
            return;
        }

        int midIndex = inputLength/2;
        int leftArr[] = new int[midIndex];
        int rightArr[] = new int[inputLength - midIndex];

        for(int i = 0; i<leftArr.length; i++){
            leftArr[i] = arr[i];
        }

        for(int i = midIndex; i<inputLength; i++){
            rightArr[i-midIndex] = arr[i];
        }

        divide(leftArr);
        divide(rightArr);
        conquer(arr, leftArr, rightArr);
    }

    public static void conquer(int arr[], int leftArr[], int rightArr[]){
        int leftLength = leftArr.length;
        int rightLength = rightArr.length;

        int i = 0;
        int j = 0;
        int k = 0;
        while(i<leftLength && j<rightLength){
            if(leftArr[i]<rightArr[j]){
                arr[k] = leftArr[i];
                i++;
            }else{
                arr[k] = rightArr[j];
                j++;
            }
            k++;
        }

        while(i<leftLength){
            arr[k] = leftArr[i];
            i++;
            k++;
        }

        while(j<rightLength){
            arr[k] = leftArr[j];
            j++;
            k++;
        }
        
    }
    
    public static void main(String args[]){
        int arr[] = {9,8,7,6,5,4,3,2,1,0};

        System.out.print("Before Sorting : "); 
        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }

        System.out.println();
        divide(arr);
        System.out.print("After Sorting : ");
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}