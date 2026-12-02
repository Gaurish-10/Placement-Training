public class BinarySearch {

    public static int binarysearch(int nums[] , int target){
        int start , end;
        start = 0;
        end = nums.length-1;
        while(start<=end){
            int mid = start + (end-start)/2;
            if(nums[mid] == target){
                return mid ;
            }
            else if(nums[mid]>target){
                end = mid -1 ;
            }
            else{
                start = mid+1;
            }
        }
        return  - 1;
    }

    public static int binarySearch(int nums[], int target){
        return binarysearch(nums, target);
    }

    public static void main(String[] args) {
        int arr[] = {2 , 3 , 4 , 6 , 8 , 12};
        int target = 8;
        int index = binarySearch(arr, target);

        if(index != -1){
            System.out.println("Element found at index " + index);
        } else {
            System.out.println("Element not found");
        }
    }
}
