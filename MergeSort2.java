class MergeSort2{
    
    public static void divide(int arr[]){
        int n = arr.length;
        
        if(n<2){
            return;
        }

        int mid = n/2;
        int leftHalf[] = new int[mid];
        int rightHalf[] = new int[n-mid];

        for(int i = 0; i<mid; i++){
            leftHalf[i] = arr[i];
        }

        for(int i = mid; i<n; i++){
            rightHalf[i-mid] = arr[i];
        }

        divide(leftHalf);
        divide(rightHalf);
        conquer(arr, leftHalf, rightHalf);

    }

    public static void conquer(int arr[], int leftHalf[], int rightHalf[]){
        int leftSize = leftHalf.length;
        int rightSize = rightHalf.length;

        int i = 0;
        int j = 0;
        int k = 0;

        while(i<leftSize && j<rightSize){
            if(leftHalf[i]<=rightHalf[j]){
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
        int arr[] = {9,66,4,2,3,1,5,7,2,44,0};

        System.out.println("Before Sorting - ");
        for(int i = 0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }

        divide(arr);
        System.out.println();
        System.out.println("After Sorting");
        for(int i = 0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }

    }
}