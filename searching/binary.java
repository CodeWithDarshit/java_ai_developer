public class binary {

  static int binary(int nums[], int target){
    int start = 0;

    int end = nums.length-1;

    while (start<=end) {
      int mid = (start+end)/2;

      if(nums[mid]==target)
        return mid;

        else if(nums[mid]>target)
          end = mid-1;
          
          else 
            start = mid-1;
        }

        return -1;  
  }

  public static void main(String[] args) {
    int nums[]={1,2,3,4,5,6,7,66,62,3,4};
    int target = 4;

    int result = binary(nums, target);

    if(result != -1){
      System.out.println("the not found " + result);
    }else{
      System.out.println("the found");
    }
  }
}