public class BubbleSort {

    public static void bubblesort(int nums[]){
        for(int i = 0; i < nums.length ; i++){
            for(int j = 0; j<nums.length-1-i ;j++ ){
                if(nums[j]>nums[j+1]){
                    int temp = nums[j];
                    nums[j] = nums[j+1];
                    nums[j+1] = temp;
                }
            }
        }
    }
    public static void main(String[] args) {
        int arr[] = {5 , 4 , 3 , 2, 1};
        bubblesort(arr);

        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i]);
            if(i < arr.length - 1){
                System.out.print(" ");
            }
        }
        System.out.println();
    }
}
