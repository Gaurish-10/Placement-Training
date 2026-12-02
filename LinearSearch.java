public class LinearSearch {

    public static int linerarsearch(int nums[] , int target){
        for(int i = 0 ; i<nums.length ; i++){
            if(nums[i] == target){
                return i;
            }
        }
        return -1;
    }

    public static int linearSearch(int nums[], int target){
        return linerarsearch(nums, target);
    }

    public static void main(String[] args) {
        int arr[] = {5, 3, 0, 8, 12, 7};
        int target = 8;
        int index = linearSearch(arr, target);

        if(index != -1){
            System.out.println("Element found at index " + index);
        } else {
            System.out.println("Element not found");
        }
    }
}
