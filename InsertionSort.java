public class InsertionSort {

    public static void insertionsort(int nums[]){
        for(int i = 1 ; i<nums.length ; i++){
            int current = nums[i];
            int prev = i-1;
            while(prev >= 0 && current < nums[prev]){
                nums[prev+1]= nums[prev];
                prev--;
            }
            nums[prev+1] = current;
        }
    }
    public static void main(String[] args) {
        int arr[] = {5 , 3 , 0 , 8 , 12 , 7};
        insertionsort(arr);

        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i]);
            if(i < arr.length - 1){
                System.out.print(" ");
            }
        }
        System.out.println();
    }
}
