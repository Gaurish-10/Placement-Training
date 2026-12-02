public class SelectionSort {

    public static void selectionsort(int nums[]){
        for (int i = 0 ; i<nums.length-1 ; i++){
            int minidx = i;
            for(int j = i+1 ; j<nums.length; j++){
                if(nums[j] < nums[minidx]){
                    minidx = j;
                }
            }
            if(minidx != i){
                int temp = nums[i];
                nums[i] = nums[minidx];
                nums[minidx] = temp;
            }
        }
    }
    public static void main(String[] args) {
        int arr[] = {5, 2, 4, 1, 3};
        selectionsort(arr);

        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i]);
            if(i < arr.length - 1){
                System.out.print(" ");
            }
        }
        System.out.println();
    }
}
